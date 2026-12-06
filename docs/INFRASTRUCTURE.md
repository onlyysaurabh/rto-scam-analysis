# Infrastructure & Passive OSINT Summary

**Assessment Date:** 2026-12-06
**Scope:** Passive OSINT and configuration exposure review surrounding the **Mparivahan NextGen** (`Mparivahan_NextGen.apk` -> `sad2s.apk`) campaign.
**Companion Documents:** [`APK_ANALYSIS.md`](APK_ANALYSIS.md) (primary technical breakdown of the APKs), [`../iocs/iocs.txt`](../iocs/iocs.txt), [`../SECURITY.md`](../SECURITY.md).

> [!IMPORTANT]
> **Key Takeaway on Infrastructure:** No sensitive server secrets, database dumps, or proprietary origin IPs were exposed directly inside the analyzed APKs or passive public telemetry. All Tailscale DNS records resolve to shared **NetActuate / HostVirtual** Funnel edge infrastructure rather than an actor-owned origin server, and the embedded Firebase values are standard client-side project identifiers. Live attacker endpoints (`shorturl[.]ly`, Tailscale Funnel, Firebase RTDB/Firestore/Storage) were **intentionally never queried or probed**.

---

## 1. Delivery Chain & Reported Context

The infection chain begins with an SMS smishing lure (verbatim incident message supplied out-of-band by the reporter; links were **not** actively fetched):

```text
Jio Alert : SPAM
Traffic Notice: Your Vehicle <REDACTED> has been fined INR 2,000 for jumping a red light View: hxxps://shorturl[.]ly/Mparivahaan-Live
```

1. **SMS Lure:** Fake traffic violation alert alleging a **`INR 2,000`** red-light fine (vehicle registration redacted).
2. **URL Shortener:** `hxxps://shorturl[.]ly/Mparivahaan-Live`.
3. **Tailscale Staging Redirect:** `hxxps://reappget[.]taild916b9[.]ts[.]net/s/YIIWXxsuqmVNWgUb`, which offers the APK download [`../samples/Mparivahan_NextGen.apk`](../samples/Mparivahan_NextGen.apk) (`SHA-256: b26d3de8...`).

---

## 2. Passive Delivery Telemetry (`taild916b9[.]ts[.]net`)

All lookups used third-party resolvers and Certificate Transparency logs (`api.certspotter.com`, `dns.google`, `rdap.org`). Zero connections were sent to `*.ts.net`.

### 2.1 Certificate Transparency Enumeration

Cert Spotter (`api.certspotter.com/v1/issuances`) identified **three** TLS certificates issued under the Tailscale tailnet `taild916b9.ts.net` (`crt.sh` returned HTTP 502 during collection):

| Hostname | Not Before (UTC) | Not After | Leaf Cert SHA-256 | Role Assessment |
|---|---|---|---|---|
| `apperst[.]taild916b9[.]ts[.]net` | `2026-12-05T04:30:59Z` | `2027-03-05` | `5698e4371bcf0aa8ff35488513536c841161ffe6702e370a56782ef00f18d595` | Sibling tailnet node (possible staging/API) |
| `reappget[.]taild916b9[.]ts[.]net` | `2026-12-05T04:32:40Z` | `2027-03-05` | `e130112c9a5d8e293521962be89347c1566edda7deb0ab9a341b9fda21480714` | Confirmed APK distribution host (~101s after `apperst`) |
| `reappdev[.]taild916b9[.]ts[.]net` | `2026-12-06T09:24:46Z` | `2027-03-06` | `dc2a2972bfb751632a2c210588ef3682d27e6bb159beca2854d50be19a0217ce` | Sibling node provisioned same day as analysis (active infra) |

### 2.2 Passive DNS & RDAP Attribution

Resolver-side queries via Google Public DNS (`dns.google/resolve`) and `rdap.org`:

| Host | IPv4 (`A`) | IPv6 (`AAAA`) | RDAP Prefix Owner |
|---|---|---|---|
| `apperst` & `reappdev` | `209[.]177[.]145[.]97`, `209[.]177[.]145[.]192` | `2607:f740:f::67`, `2607:f740:f::b31` | **NetActuate / HostVirtual** (`VR-NY-CLOUD-01`, `209.177.145.0/24`) |
| `reappget` | `185[.]40[.]234[.]37`, `[.]172`, `[.]210` | `2a00:dd80:20::e3d`, `::274`, `::ae9` | **NetActuate / HostVirtual** (`EU-HOSTVIRTUAL-234`, `185.40.234.0/24`, DE) |

**Interpretation:** Because Tailscale Funnel terminates TLS at shared NetActuate/HostVirtual edge relays rather than exposing the underlying operator machine's WAN IP, blocking those IPs is ineffective and misattributes provider infrastructure. Enforcement should target the tailnet identifier (`taild916b9`) directly via Tailscale Abuse.

---

## 3. Firebase Configuration & Credential Exposure Assessment

Stage 2 (`sad2s.apk`, [`../evidence/stage2/strings.xml`](../evidence/stage2/strings.xml)) embeds standard Firebase project configuration resources (protected from resource shrinking via [`../evidence/stage2/firebase_common_keep.xml`](../evidence/stage2/firebase_common_keep.xml)):

| Item | Embedded Value | Classification & Actual Exposure Risk |
|---|---|---|
| Firebase Project ID | `ghostx-panel` | Public project identifier tied to the GhostX campaign. |
| Realtime Database | `hxxps://ghostx-panel-default-rtdb[.]firebaseio[.]com` | C2/exfil backend URL. Listed by 2 threat feeds on `isMalicious` (`2026-10-19` – `2026-12-06`); zero OTX pulses / zero urlscan hits on 2026-12-06. Current Firebase Security Rules were **not probed**. |
| Storage Bucket | `ghostx-panel[.]firebasestorage[.]app` | Artifact bucket identifier. Listed by 4 feeds on `isMalicious` (`2026-10-19` – `2026-12-06`); NXDOMAIN on bare `A` lookup (expected for bucket hostnames without checking Storage APIs). |
| FCM Sender ID | `407145950785` | Project number; high-value threat-intel pivot across APKs. |
| Google App ID | `1:407145950785:android:e80dffb1beeab689fea0c0` | Client app registration ID for this build. |
| OAuth Web Client ID | `407145950785-at7kjj892ouaqpiuliv64bi9n65k5cgb[.]apps[.]googleusercontent[.]com` | Indicates Firebase/Google auth client provisioning. |
| Google API Key | `AIzaSyB2eDre6O_WIEpCwek8Ff-vRb15m-oTAQc` | **Not a leaked backend secret** — Android Firebase keys are client identifiers by specification; data safety relies on Security Rules / App Check / API key restrictions (uninspectable statically). |
| Stage-1 Vault Key | `5QKa9iQBGMHfPjm/mjPmK1G6TxLtjrySIcWFGmcEUTE=` | 32-byte payload decryption key in manifest meta-data (`vault_payload_key`). Only protects the offline Stage-1 asset bundle (`CRLX`/`SVLT`). |
| Stage-1 `stats` config | *(omitted in `vault-config.json`)* | While Stage-1 code supports telemetry upload (`stats.apiUrl`, `jobId`, `jobName`), no URL was embedded in this sample. |

**Bottom line on Secrets:** There are **no hardcoded passwords, private API tokens, SSH keys, or reachable origin IPs** inside either APK. Furthermore, embedded `libhev-socks5-server.so` exposes only standard open-source configuration getters without an embedded remote SOCKS endpoint, and the actual HTTP C2 panel domain inside Stage 2 remains behind DPT native packing (likely loaded dynamically via Firestore `app_config/network.baseUrl`, per sibling GhostX reporting).

---

## 4. Attribution & Ecosystem Pivots

Passive code and infrastructure comparisons link this build with high confidence to the publicly documented **GhostX / GhostBat** (also dubbed **NexusPanel**) campaign:

- **Shared Campaign Identifiers:** `ghostx-panel` Firebase project ID, FCM sender ID `407145950785`, `com.veltrix.*` internal Android package lineage, mParivahan/e-challan lure styling, identical CRLX/SVLT Stage-1 fake Google Play shell (`com.shell.template`), and exact `10.99.0.1/32` `BlockingVpnService` subnet.
- **Public References:**
  - Cyble (2026-10-15): *The GhostX Ecosystem: Forged In Transit, Licensed To Deceive* (documented earlier historical exposure of `ghostx-panel` RTDB records, tasking, and mParivahan NextGen lures).
  - Mallory (Oct 2026): *GhostX Ecosystem Delivers Android RAT That Captures Payment PINs in India*.
  - Public GitHub analyses (`swayam5342/malware-analysis`, `PMorningstar98/Parth-Jamodkar`, Nov 2026): documented sibling `com.veltrix.connect` samples bootstrapping `https://nexus-systemm[.]com/api/` (fallback `https://nexus-panel[.]in/api/`) from Firestore `app_config/network`, and historical RTDB deletion prior to Nov 19, 2026.

### Sibling & Historical Domain Status (Passive DoH, 2026-12-06)

*(Treat all items below as ecosystem-level research pivots — **not** verified directly inside `sad2s.apk`'s encrypted DEX.)*

- `nexus-systemm[.]com`: Registered with Njalla nameservers (`1-ceci.njalla.do`, `2-nest.pipe.ma`, `3-pas.njalla.in`), wildcard CT certs (`*.nexus-systemm.com`), **no A/AAAA records** returned on 2026-12-06.
- `nexus-panel[.]in` & `2ie5ks[.]top`: `NXDOMAIN` (no A/AAAA/NS records).
- `api[.]cloudsettle[.]org` (related variant): Resolves to Cloudflare edge (`104.26.0.234`, `104.26.1.234`, `172.67.68.251`).
- **Pass-3 Lookalike Delivery Pivot (`urlscan.io` filename search `filename:Mparivahan* AND date:>2026-11-06`):** Returned 70 rows (0 official `.gov.in`/`.nic.in` rows), surfacing 11 unverified campaign lookalike URLs (recorded in [`../iocs/iocs.txt`](../iocs/iocs.txt)).

---

## 5. Rules of Engagement & Actionable Reporting Channels

The following active checks were **explicitly avoided** to respect authorization boundaries and preserve OPSEC:
- Fetching `shorturl[.]ly/Mparivahaan-Live`, `reappget[.]taild916b9[.]ts[.]net`, or any Pass-3 lookalike URL.
- Querying, reading, writing, or testing security rules on `ghostx-panel` RTDB / Firestore / Storage.
- Testing the Firebase API key or interacting with any listener/proxy endpoint.

**Recommended Abuse Reports:**
1. **Google / Firebase Abuse:** Project `ghostx-panel`, sender ID `407145950785`, RTDB host `ghostx-panel-default-rtdb[.]firebaseio[.]com`, Storage bucket `ghostx-panel[.]firebasestorage[.]app`, client key prefix `AIzaSyB2e...`.
2. **Tailscale Abuse:** Report tailnet `taild916b9` (`apperst`, `reappget`, `reappdev`).
3. **URL Shortener (`shorturl.ly`):** Report slug `Mparivahaan-Live`.
4. **CERT-In (`incident@cert-in.org.in`):** Submit APK hashes, Firebase IDs, smishing lure text/shortlink, and technical indicators in [`APK_ANALYSIS.md`](APK_ANALYSIS.md).

---

## 6. Passive Monitoring Reproduction

Re-run passive checks from `<repo-root>` without contacting attacker hosts:

```bash
# Certificate Transparency check on the Tailscale tailnet
curl -s --max-time 30 'https://api.certspotter.com/v1/issuances?domain=taild916b9.ts.net&include_subdomains=true&expand=dns_names' \
  | jq -r '.[] | [.not_before, .not_after, (.dns_names|join(",")), .cert_sha256] | @tsv' | sort

# Resolver-side DoH lookup for sibling nodes
for h in reappget apperst reappdev; do
  for t in A AAAA; do
    printf '%s %s: ' "$h" "$t"
    curl -s --max-time 15 "https://dns.google/resolve?name=${h}.taild916b9.ts.net&type=$t" \
      | jq -r '[.Answer[]?.data] | join(" ")'
  done
done

# URLScan filename pivot for copycat mParivahan deliveries (passive index)
curl -sG --max-time 30 'https://urlscan.io/api/v1/search/' \
  --data-urlencode 'q=filename:Mparivahan* AND date:>2026-11-06' \
  | jq -r '.results[]? | [.page.domain, .task.url] | @tsv' | sort -u
```

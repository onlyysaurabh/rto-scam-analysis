# Infrastructure & Passive OSINT Summary

**Assessment Date:** 2026-12-06
**Last Passive Recheck:** 2026-12-14 (§7, pass 4)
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

Cert Spotter (`api.certspotter.com/v1/issuances`) identified **three** TLS certificates issued under the Tailscale tailnet `taild916b9[.]ts[.]net` as of 2026-12-06 (`crt.sh` returned HTTP 502 during collection; pass 4 in §7 finds six):

| Hostname | Not Before (UTC) | Not After | Leaf Cert SHA-256 | Role Assessment |
|---|---|---|---|---|
| `apperst[.]taild916b9[.]ts[.]net` | `2026-12-05T04:30:59Z` | `2027-03-05` | `5698e4371bcf0aa8ff35488513536c841161ffe6702e370a56782ef00f18d595` | Sibling tailnet node (possible staging/API) |
| `reappget[.]taild916b9[.]ts[.]net` | `2026-12-05T04:32:40Z` | `2027-03-05` | `e130112c9a5d8e293521962be89347c1566edda7deb0ab9a341b9fda21480714` | Confirmed APK distribution host (~101s after `apperst`) |
| `reappdev[.]taild916b9[.]ts[.]net` | `2026-12-06T09:24:46Z` | `2027-03-06` | `dc2a2972bfb751632a2c210588ef3682d27e6bb159beca2854d50be19a0217ce` | Sibling node provisioned same day as analysis (active infra) |

### 2.2 Passive DNS & RDAP Attribution

Resolver-side queries via Google Public DNS (`dns.google/resolve`) and `rdap.org`:

| Host | IPv4 (`A`) | IPv6 (`AAAA`) | RDAP Prefix Owner |
|---|---|---|---|
| `apperst` & `reappdev` | `209[.]177[.]145[.]97`, `209[.]177[.]145[.]192` | `2607:f740:f::67`, `2607:f740:f::b31` | **NetActuate / HostVirtual** (`VR-NY-CLOUD-01`, `209[.]177[.]145[.]0/24`) |
| `reappget` | `185[.]40[.]234[.]37`, `185[.]40[.]234[.]172`, `185[.]40[.]234[.]210` | `2a00:dd80:20::e3d`, `::274`, `::ae9` | **NetActuate / HostVirtual** (`EU-HOSTVIRTUAL-234`, `185[.]40[.]234[.]0/24`, DE) |

Full IPv6 addresses are recorded in [`../iocs/iocs.txt`](../iocs/iocs.txt). **Interpretation:** Because Tailscale Funnel terminates TLS at shared NetActuate/HostVirtual edge relays rather than exposing the underlying operator machine's WAN IP, blocking those IPs is ineffective and misattributes provider infrastructure. Enforcement should target the tailnet identifier (`taild916b9`) directly via Tailscale Abuse.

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
| Google API Key | `AIzaSyB2e...` (full value in raw evidence [`../evidence/stage2/strings.xml`](../evidence/stage2/strings.xml)) | **Not a leaked backend secret** — Android Firebase keys are client identifiers by specification; data safety relies on Security Rules / App Check / API key restrictions (uninspectable statically). |
| Stage-1 Vault Key | `5QKa9iQB...E=` (full value only in raw evidence manifest meta-data) | 32-byte payload decryption key in manifest meta-data (`vault_payload_key`). Only protects the offline Stage-1 asset bundle (`CRLX`/`SVLT`). |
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

- `nexus-systemm[.]com`: Registered with Njalla nameservers (`1-ceci.njalla.do`, `2-nest.pipe.ma`, `3-pas.njalla.in`), wildcard CT certs for `nexus-systemm[.]com`, **no A/AAAA records** returned on 2026-12-06.
- `nexus-panel[.]in` & `2ie5ks[.]top`: `NXDOMAIN` (no A/AAAA/NS records).
- `api[.]cloudsettle[.]org` (related variant): Resolves to Cloudflare edge (`104[.]26[.]0[.]234`, `104[.]26[.]1[.]234`, `172[.]67[.]68[.]251`; rotated at pass 4, §7).
- **Pass-3 Lookalike Delivery Pivot (`urlscan.io` filename search `filename:Mparivahan* AND date:>2026-11-06`):** Returned 70 rows (0 official `.gov.in`/`.nic.in` rows), surfacing 11 unverified campaign lookalike URLs (recorded in [`../iocs/iocs.txt`](../iocs/iocs.txt)).

---

## 5. Rules of Engagement & Actionable Reporting Channels

The following active checks were **explicitly avoided** to respect authorization boundaries and preserve OPSEC:
- Fetching `shorturl[.]ly/Mparivahaan-Live`, `reappget[.]taild916b9[.]ts[.]net`, or any Pass-3 lookalike URL.
- Querying, reading, writing, or testing security rules on `ghostx-panel` RTDB / Firestore / Storage.
- Testing the Firebase API key or interacting with any listener/proxy endpoint.

**Recommended Abuse Reports:**
1. **Google / Firebase Abuse:** Project `ghostx-panel`, sender ID `407145950785`, RTDB host `ghostx-panel-default-rtdb[.]firebaseio[.]com`, Storage bucket `ghostx-panel[.]firebasestorage[.]app`, client key prefix `AIzaSyB2e...`.
2. **Tailscale Abuse:** Report tailnet `taild916b9` (`apperst`, `reappget`, `reappdev`, plus pass-4 nodes `localmachinex`, `makerbrop`, `goproapps` — §7).
3. **URL Shortener (`shorturl[.]ly`):** Report slug `Mparivahaan-Live`.
4. **CERT-In (`incident@cert-in.org.in`):** Submit APK hashes, Firebase IDs, smishing lure text/shortlink, and technical indicators in [`APK_ANALYSIS.md`](APK_ANALYSIS.md).

---

## 6. Passive Monitoring Reproduction

Re-run passive checks from `<repo-root>` without contacting attacker hosts:

```bash
# Certificate Transparency check on the Tailscale tailnet
curl -s --max-time 30 'https://api.certspotter.com/v1/issuances?domain=taild916b9.ts.net&include_subdomains=true&expand=dns_names' \
  | jq -r '.[] | [.not_before, .not_after, (.dns_names|join(",")), .cert_sha256] | @tsv' | sort

# Resolver-side DoH lookup for sibling nodes
for h in reappget apperst reappdev localmachinex makerbrop goproapps; do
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

---

## 7. Pass 4 Passive Recheck (2026-12-14)

**Method:** same passive-only sources as §2/§6 (Cert Spotter CT, Google DoH, RDAP for changed IPs only, `ismalicious.com`, OTX, urlscan). Attacker hostnames only as third-party query parameters; no attacker/Firebase/shortener host contacted, no local resolver, no APK execution. Limits carry over: empty DoH answer means no record returned (never proof of takedown), edge IPs are shared provider infrastructure, and `crt.sh` returned `[]` (HTTP 200, 2 bytes) on 3 attempts this pass — treated as no data, with Cert Spotter remaining the CT source of record.

| Asset | Observation (2026-12-14) | Delta vs 2026-12-06 | Assessment |
|---|---|---|---|
| `taild916b9[.]ts[.]net` CT total | 6 certs: 3 pass-3 nodes + `localmachinex` (2026-12-07T14:20:45Z), `makerbrop` (2026-12-08T19:56:25Z), `goproapps` (2026-12-13T11:00:41Z) | +3 nodes minted after pass 3 | Tailnet still actively onboarding nodes; report the tailnet id, not a node list |
| `localmachinex[.]taild916b9[.]ts[.]net` | New leaf `576873d3…f7dc2ff5a`; DoH A `176[.]58[.]90[.]46`, `176[.]58[.]90[.]63`, `176[.]58[.]90[.]145`; AAAA `2a00:dd80:3e::47e`, `::e2c`, `::b3a` | New node + new edge range | RDAP `NETACTUATE-PARIS` (`176[.]58[.]90[.]0/24`); shared edge, not actor origin (full leaf sha256 in iocs) |
| `makerbrop[.]taild916b9[.]ts[.]net` | New leaf `58ee89bf…f1084219b9`; DoH A `185[.]40[.]234[.]37`, `185[.]40[.]234[.]172`, `185[.]40[.]234[.]210`; AAAA `2a00:dd80:20::e3d`, `::ae9`, `::274` | New node on former `reappget` edge set | Same NetActuate/HostVirtual pool as pass-3 `reappget`; rename/repoint is inference only |
| `goproapps[.]taild916b9[.]ts[.]net` | New leaf `2f0b4b5d…d0ca5d3c12fe9b024c9ded6f8ec25d`; DoH A `209[.]177[.]145[.]97`, `209[.]177[.]145[.]192`; AAAA `2607:f740:f::67`, `::b31` | New node on `reappdev`/`apperst` pool | Shared edge, not actor origin |
| `reappget[.]taild916b9[.]ts[.]net` DNS | DoH Status 3, no A/AAAA returned; original CT leaf unchanged | Resolved at pass 3 | No record returned — not proof of takedown or expiry |
| `apperst[.]taild916b9[.]ts[.]net` DNS | DoH Status 3, no A/AAAA returned; original CT leaf unchanged | Resolved at pass 3 | No record returned — not proof of takedown or expiry |
| `reappdev[.]taild916b9[.]ts[.]net` DNS | A `209[.]177[.]145[.]97`, `209[.]177[.]145[.]192`; AAAA `2607:f740:f::67`, `::b31` | Unchanged | Only pass-3 node still resolving at pass 4 |
| `reappget` urlscan index | 3 hits: original slug (2026-12-06), new `/s/453UuW94cITMFjbN` (2026-12-08), `shorturl[.]ly/mpaarivahaan` landing task (2026-12-07) | New slug + new shortlink spelling in index | Unverified leads from passive index only; nothing fetched (defanged in iocs) |
| `ghostx-panel` RTDB host | DoH resolves to Google ranges; isMalicious 2 sources, last seen 2026-12-14; OTX 0 pulses; urlscan domain total 0 | Last-seen advanced 2026-12-06 → 2026-12-14; feed counts unchanged | Provider addresses are not actor infra; Firebase rules still not probed |
| `ghostx-panel` Storage host | Bare A/AAAA/NS Status 3; isMalicious 4 sources, last seen 2026-12-14; OTX 0 pulses | Same bare-host result; last-seen advanced | Unchanged assessment |
| Stage-1 SHA-256 on urlscan | `hash:b26d3de8…cb539` total 0 | Hash pivot added pass 4 (still 0) | No indexed scan of this exact sample |
| `nexus-systemm[.]com` | Njalla NS unchanged, no A/AAAA returned | Unchanged | Dormant ecosystem pivot |
| `nexus-panel[.]in` / `2ie5ks[.]top` | NXDOMAIN (Status 3) for A/AAAA/NS | Unchanged | No record returned |
| `api[.]cloudsettle[.]org` | Cloudflare A `172[.]67[.]163[.]162`, `104[.]21[.]65[.]135`; AAAA `2606:4700:3033::6815:4187`, `2606:4700:3037::ac43:a3a2` | Edge addresses rotated vs pass 3 | Cloudflare anycast rotation; not actor origin |
| urlscan filename pivot | `filename:Mparivahan* AND date:>2026-12-06`: 43 rows, 20 unique page domains, 0 `gov.in`/`nic.in` rows | New lookalike wave 2026-12-07 to 2026-12-14 | Unverified delivery leads (defanged domains in iocs pass-4 block); nothing fetched |

**Reporting delta:** abuse targets unchanged except the tailnet node list expands to six nodes (report the tailnet id plus all names, including the three pass-4 nodes), and the urlscan index adds one new `reappget` slug and one new shortlink spelling (both unverified leads). Firebase report identifiers are unchanged.

**Reproduction (pass 4):**

```bash
# CT delta (source of record)
curl -s --max-time 30 'https://api.certspotter.com/v1/issuances?domain=taild916b9.ts.net&include_subdomains=true&expand=dns_names' \
  | jq -r '.[] | [.not_before, .not_after, (.dns_names|join(",")), .cert_sha256] | @tsv' | sort

# DoH for all six nodes (resolver-side only)
for h in reappget apperst reappdev localmachinex makerbrop goproapps; do
  for t in A AAAA; do
    printf '%s %s ' "$h" "$t"
    curl -s --max-time 15 "https://dns.google/resolve?name=${h}.taild916b9.ts.net&type=$t" \
      | jq -r '[.Status, ([.Answer[]?.data]|join(" "))] | @tsv'
  done
done
curl -sL --max-time 20 "https://rdap.org/ip/176.58.90.46" | jq -r '[.name, .handle] | @tsv'  # changed range only

# Threat-feed / index checks (passive)
curl -sL --max-time 20 "https://ismalicious.com/domain/ghostx-panel-default-rtdb.firebaseio.com" \
  | grep -io 'last seen on a list [0-9-]*' | head -1
curl -s --max-time 20 "https://otx.alienvault.com/api/v1/indicators/domain/ghostx-panel-default-rtdb.firebaseio.com/general" \
  | jq -r '(.pulse_info.pulses//[])|length'
curl -sG --max-time 30 'https://urlscan.io/api/v1/search/' \
  --data-urlencode 'q=filename:Mparivahan* AND date:>2026-12-06' | jq -r '.total'
curl -sG --max-time 30 'https://urlscan.io/api/v1/search/' \
  --data-urlencode 'q=hash:b26d3de8cd939b6441b4218da50c7f91437ea104a76cf11a72cf6be7ce3cb539' | jq -r '.total'
```

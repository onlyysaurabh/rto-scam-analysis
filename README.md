# Mparivahan NextGen — Two-Stage Android Malware Analysis

Static reverse engineering and passive threat-intelligence documentation of an Android banking/credential-theft campaign impersonating India's **mParivahan / NextGen mParivahan** RTO e-Challan portal (`Mparivahan_NextGen.apk` → `sad2s.apk`).

> [!CAUTION]
> **Live Malware Sample Inside [`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk):** The supplied Stage 1 dropper APK is preserved in `samples/` so the static scripts work out of the box. Never install or execute it on any personal phone or networked machine. Secondary binaries (`sad2s.apk`, extracted `.dex`, native `.so`, encrypted `.cfg`) remain excluded from git via [`.gitignore`](.gitignore). Read [`SECURITY.md`](SECURITY.md) first.

---

## Reported Phishing Trigger

The campaign starts with an SMS smishing lure (links intentionally not actively fetched during analysis):

```text
Jio Alert : SPAM
Traffic Notice: Your Vehicle <REDACTED> has been fined INR 2,000 for jumping a red light View: hxxps://shorturl[.]ly/Mparivahaan-Live
```

The shortlink redirects to `hxxps://reappget[.]taild916b9[.]ts[.]net/s/YIIWXxsuqmVNWgUb`, which offers the malicious dropper [`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk) (`SHA-256: b26d3de8...`).

---

## Key Highlights

- **Primary Focus — Deep APK Analysis ([`docs/APK_ANALYSIS.md`](docs/APK_ANALYSIS.md)):**
  - **Stage 1 (`net.cobalt.note.app`, `Mparivahan_NextGen.apk`):** Drops Stage 2 from a `CRLX v1 → SVLT v2` two-key XOR asset (`assets/qod10nsx.zip`) using a manifest key (`vault_payload_key`). Masks itself with an intentionally malformed **56.86 MB** `AndroidManifest.xml` (948 chunks, corrupt first `STRING_POOL`, injected invalid blocks), **157 decoy privileged permissions** hiding **6 functional permissions**, and **80 disabled decoy `.internal.C_*` components** in `classes2.dex`.
  - **Fake Google Play Updater + `BlockingVpnService` Blackhole:** Displays a WebView Play Store lure (`SearchMessageUtils`) over `ShellWebChannel`, requests a `10.99.0.1/32` (`0.0.0.0/0`) VPN via `UploadModel` that never forwards traffic — instead exempting **14 chat apps**, **WebView/Chrome browsers**, and Stage 1/2 while starving Play Protect/GMS/AVs of connectivity during sideloading, then cleanly stopping once installed. Handles both **Xiaomi/MIUI** (`NotificationClient` FileProvider `ACTION_VIEW`) and standard AOSP (`PackageInstaller.Session` with spoofed `play.google.com` originating/referrer URIs).
  - **Stage 2 (`ayc.npxpndk.oyjnxuesz` / `com.veltrix.documents.*`, `sad2s.apk`):** Hidden from the Android launcher (`category.INFO` instead of `LAUNCHER`; `excludeFromRecents="true"` across all 14 Activities) and wrapped in open-source `luoyesiqiu/dpt-shell` (`lib830f622c2304076e.so` across 4 ISAs unpacking `assets/meta/shard.cfg` at entropy `8.000`). **17 decoded layout XMLs** expose a multi-step **₹1 "refundable owner verification fee"** lure with dynamic `upi_warning_banner` / `card_warning_banner` method coercion to harvest **phone numbers, vehicle registrations, full card PAN/expiry/CVV, and UPI PINs**, supported by SMS/OTP interception (`SmsReceiver`, `sms_v2_outbox.db`), `MyNotificationListener`, `BootReceiver`, Firebase (`ghostx-panel`), and `libhev-socks5-server.so`.
- **Passive Infrastructure Assessment ([`docs/INFRASTRUCTURE.md`](docs/INFRASTRUCTURE.md)):**
  - Infrastructure exposure analysis revealed **no significant secrets or actor origin IPs** inside the APKs: Tailscale delivery nodes (`apperst`, `reappget`, `reappdev` under `taild916b9[.]ts[.]net`) resolve to shared **NetActuate / HostVirtual** Funnel edge relays, and embedded Firebase config strings are standard public client identifiers. Live C2/Firebase endpoints were never queried or probed.

---

## Two-Stage Architecture at a Glance

```text
SMS Lure (INR 2,000 traffic fine)
  └─ hxxps://shorturl[.]ly/Mparivahaan-Live
       └─ hxxps://reappget[.]taild916b9[.]ts[.]net/s/YIIWXxsuqmVNWgUb
            └─ Mparivahan_NextGen.apk         [Stage 1: net.cobalt.note.app Dropper]
                 ├─ 56.86 MB malformed AXML manifest (reconstructed via scripts/reconstruct_manifest.py)
                 ├─ CRLX v1 -> SVLT v2 XOR decrypt (key in manifest -> sad2s.apk + fake Play UI)
                 ├─ BlockingVpnService (10.99.0.1/32 dead TUN blackholing non-exempt apps)
                 ├─ Unknown Sources + Xiaomi/AOSP PackageInstaller -> explicit launch of SplashActivity
                 └─ payload/sad2s.apk         [Stage 2: ayc.npxpndk.oyjnxuesz DPT Payload]
                      ├─ luoyesiqiu/dpt-shell (4-ISA lib830f622c2304076e.so -> shard.cfg)
                      ├─ 17 phishing layouts (₹1 verify fee -> Card PAN/CVV + UPI PIN retry loops)
                      ├─ SmsReceiver (sms_v2_outbox.db) + MyNotificationListener + BootReceiver
                      └─ Firebase ghostx-panel (FCM/RTDB/Firestore) + libhev-socks5-server.so
```

---

## Repository Structure

```text
.
├── README.md                          # Repository overview and quickstart
├── SECURITY.md                        # Safe-handling policy & artifact retention notice
├── .gitignore                         # Excludes work/, unpacked .dex/.so/.bin/.cfg; keeps samples/Mparivahan_NextGen.apk
├── samples/
│   └── Mparivahan_NextGen.apk         # Supplied Stage 1 dropper sample (SHA-256 b26d3de8...)
├── docs/
│   ├── APK_ANALYSIS.md                # Full Stage 1 & Stage 2 architecture, flow, permissions & native report
│   └── INFRASTRUCTURE.md              # Passive CT/DNS/RDAP OSINT, exposure assessment & GhostX attribution
├── iocs/
│   └── iocs.txt                       # Defanged IOCs (URLs, hashes, certs, Firebase IDs, paths, pivots)
├── scripts/
│   ├── reconstruct_manifest.py        # Strips injected AXML blocks from Stage 1's 56.86 MB manifest -> clean XML
│   ├── decrypt_payload.py             # Reverses CRLX v1 -> SVLT v2 XOR stream from manifest key -> work/
│   ├── dex_inventory.py               # Enumerates DEX classes, methods, strings & IOCs via androguard
│   └── hunt_packed_dex.py             # Measures Stage 2 DPT asset entropy & probes for DEX/zlib headers
└── evidence/                          # Non-executable static evidence only (~1.9 MB total)
    ├── hashes/                        # MD5 / SHA-1 / SHA-256 of Stage 1, Stage 2, and qod10nsx.zip
    ├── stage1/
    │   ├── AndroidManifest.xml        # Reconstructed Stage 1 manifest (596 lines, 163 permissions)
    │   ├── badging.txt                # aapt badging output (showing unknown AXML block warnings)
    │   ├── signature.txt              # apksigner AXML error + keytool X.509 cert (CN=np, Nanjing/Jiangsu)
    │   ├── zip_listing.txt            # Stage 1 ZIP listing with falsified timestamps
    │   ├── dex_classes.txt            # Stage 1 DEX class/method/string counts (479 + 80 classes)
    │   ├── ioc_hits.txt               # Regex IOC scan from Stage 1 DEX strings
    │   ├── vault/                     # Decoded non-binary fake Google Play UI & vault-config.json
    │   └── decompiled/                # Sanitized Stage 1 custom Java classes (net.cobalt.note.app + helpers)
    └── stage2/
        ├── AndroidManifest.xml        # Decoded Stage 2 manifest (18 permissions, com.veltrix.documents.*)
        ├── badging.txt                # aapt badging summary for sad2s.apk
        ├── signature.txt              # keytool X.509 cert (CN=editor)
        ├── zip_listing.txt            # sad2s.apk ZIP entry inventory (1,194 entries)
        ├── strings.xml                # Decoded resource strings (Firebase & payment UI copy)
        ├── kotlin-tooling-metadata.json
        ├── firebase_common_keep.xml   # Keeps ghostx-panel Firebase strings across shrinking
        ├── res_xml/                   # backup_rules.xml (sms_v2_outbox.db), authenticator/sync_adapter.xml
        ├── layouts/                   # 17 phishing & payment-harvesting layout XMLs
        └── dpt_stub/                  # Sanitized 6-class DPT loader stub (ayc.npxpndk.oyjnxuesz.shell.*)
```

---

## Reproducing Static Analysis Locally

Inside an isolated offline analysis environment (`androguard` installed), run directly against the bundled [`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk) (`work/` is gitignored):

```bash
# Reconstruct Stage 1's malformed 56.86 MB AndroidManifest.xml -> work/stage1_AndroidManifest.xml
python3 scripts/reconstruct_manifest.py

# Decrypt assets/qod10nsx.zip (CRLX v1 -> SVLT v2) -> work/payload_unzip/
python3 scripts/decrypt_payload.py

# Inventory DEX classes, strings & IOCs -> work/{dex_classes,dex_strings,ioc_hits}.txt
python3 scripts/dex_inventory.py

# Inspect Stage 2 DPT asset entropy & scan for plain/XOR DEX headers
python3 scripts/hunt_packed_dex.py
```

---

## Limitations & Responsible Disclosure

- **Dynamic DEX Unpacking Not Performed:** Stage 2 (`sad2s.apk`) encrypts its core application logic in `assets/meta/shard.cfg` (`7.45 MB`, entropy `8.000`) via `luoyesiqiu/dpt-shell`. Behavior documented in [`docs/APK_ANALYSIS.md`](docs/APK_ANALYSIS.md) is grounded in verified static evidence (Stage 1 decompiled Java, Stage 2 manifest, resources, 17 UI layouts, XML configs, and native ELF exports).
- **Zero Active Probing:** No attacker URLs, Tailscale hosts, Firebase databases, or shortlinks were contacted. Abuse reporting contacts for Google Firebase, Tailscale, `shorturl.ly`, and CERT-In are listed in [`docs/INFRASTRUCTURE.md`](docs/INFRASTRUCTURE.md#5-rules-of-engagement--actionable-reporting-channels).

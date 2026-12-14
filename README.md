# Mparivahan NextGen — Two-Stage Android Banking Trojan Analysis

Static reverse engineering, cryptanalysis, and passive threat-intelligence documentation of an Android banking/credential-theft campaign impersonating India's official **mParivahan / NextGen mParivahan** (MoRTH / NIC) RTO e-Challan portal (`Mparivahan_NextGen.apk` → `sad2s.apk`), linked with high confidence to the **GhostX / GhostBat (`NexusPanel`)** ecosystem.

📖 **[Deep APK Analysis](docs/APK_ANALYSIS.md)** · 🌐 **[Infrastructure & OSINT](docs/INFRASTRUCTURE.md)** · 🎯 **[Defanged IOCs](iocs/iocs.txt)** · 🛡️ **[Safe Handling Policy](SECURITY.md)** · 🧪 **[Analysis Scripts](scripts/)** · 📂 **[Static Evidence](evidence/)**

> [!CAUTION]
> **Live Malware Sample Included ([`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk)):** The Stage 1 dropper APK is preserved in `samples/` so the static Python scripts work reproducibly out of the box. **Never install or execute it on any personal phone or networked machine.** Secondary unpacked binaries (`sad2s.apk`, extracted `.dex`, native `.so`, encrypted `.cfg`) remain excluded from git via [`.gitignore`](.gitignore). Read [`SECURITY.md`](SECURITY.md) before handling any artifacts.

---

## Documentation Map

Use this index to jump directly to the verified technical reports, raw static evidence, and reproduction workflows:

| Document / Resource | What It Covers | Direct Section Links |
|---|---|---|
| **[`docs/APK_ANALYSIS.md`](docs/APK_ANALYSIS.md)** | Complete Stage 1 & Stage 2 static reverse engineering, Java/AXML/ELF/layout findings, and Mermaid flow diagrams | [0. 9-Step Victim Walkthrough](docs/APK_ANALYSIS.md#0-incident-trigger--end-to-end-walkthrough-what-does-it-actually-do) · [1. Sample Metadata](docs/APK_ANALYSIS.md#1-sample-summary--build-metadata) · [2. Architecture & Component Maps](docs/APK_ANALYSIS.md#2-two-stage-architecture) · [3. Permissions Audit](docs/APK_ANALYSIS.md#3-permissions-audit--risk-analysis) · [4. Stage 1 Dropper Internals](docs/APK_ANALYSIS.md#4-stage-1-end-to-end-execution-flow-mparivahan_nextgenapk) · [5. Stage 2 DPT & Phishing UI](docs/APK_ANALYSIS.md#5-stage-2-analysis-sad2sapk--dpt-packed-payload) · [6. Reproduction & Frida Next Steps](docs/APK_ANALYSIS.md#6-reproducing-static-analysis--next-dynamic-steps) |
| **[`docs/INFRASTRUCTURE.md`](docs/INFRASTRUCTURE.md)** | Passive OSINT (CT/DNS/RDAP/URLScan), secret exposure audit, GhostX attribution, and abuse reporting | [1. Delivery Chain](docs/INFRASTRUCTURE.md#1-delivery-chain--reported-context) · [2. Tailscale CT & Passive DNS](docs/INFRASTRUCTURE.md#2-passive-delivery-telemetry-taild916b9tsnet) · [3. Firebase Exposure Audit](docs/INFRASTRUCTURE.md#3-firebase-configuration--credential-exposure-assessment) · [4. Attribution & Pivots](docs/INFRASTRUCTURE.md#4-attribution--ecosystem-pivots) · [5. Abuse Contacts](docs/INFRASTRUCTURE.md#5-rules-of-engagement--actionable-reporting-channels) · [6. Passive Monitoring CLI](docs/INFRASTRUCTURE.md#6-passive-monitoring-reproduction) |
| **[`iocs/iocs.txt`](iocs/iocs.txt)** | Defanged network, cryptographic, package, file-path, and ecosystem indicators | Full IOC list (URLs, SHA-256/SHA-1/MD5, X.509 certs, Firebase IDs, VPN/DB markers, pass-3/4 pivots) |
| **[`SECURITY.md`](SECURITY.md)** | Retention boundaries, offline analysis rules, and CSIRT guidance | [Purpose & Scope](SECURITY.md#purpose--scope) · [Artifact Retention](SECURITY.md#artifact-retention-policy) · [Safe Handling](SECURITY.md#safe-handling-guidelines) · [Reporting Infrastructure](SECURITY.md#reporting-active-infrastructure) |
| **[`scripts/`](scripts/)** | Reproducible Python tooling for manifest repair, XOR decryption, DEX inventory, and DPT entropy scanning | [`reconstruct_manifest.py`](scripts/reconstruct_manifest.py) · [`decrypt_payload.py`](scripts/decrypt_payload.py) · [`dex_inventory.py`](scripts/dex_inventory.py) · [`hunt_packed_dex.py`](scripts/hunt_packed_dex.py) |
| **[`evidence/`](evidence/)** | Static dumps (~1.3 MB; vault HTML/JS is attacker code — do not open in a browser) extracted from both stages | [`hashes/`](evidence/hashes/) · [`stage1/decompiled/`](evidence/stage1/decompiled/) · [`stage1/vault/`](evidence/stage1/vault/) · [`stage2/layouts/`](evidence/stage2/layouts/) · [`stage2/dpt_stub/`](evidence/stage2/dpt_stub/) |

---

## Reported Smishing Lure & Specimen Dossier

The campaign initiates with an SMS smishing lure (links intentionally not fetched during analysis; see [`docs/INFRASTRUCTURE.md`](docs/INFRASTRUCTURE.md#1-delivery-chain--reported-context)):

```text
Jio Alert : SPAM
Traffic Notice: Your Vehicle <REDACTED> has been fined INR 2,000 for jumping a red light View: hxxps://shorturl[.]ly/Mparivahaan-Live
```

The shortlink redirects to `hxxps://reappget[.]taild916b9[.]ts[.]net/s/YIIWXxsuqmVNWgUb`, serving the Stage 1 dropper [`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk).

| Forensic Attribute | Stage 1 Dropper (`Mparivahan_NextGen.apk`) | Stage 2 Payload (`payload/sad2s.apk`) |
|---|---|---|
| **Role** | Obfuscated Dropper & Fake Google Play Updater (`com.shell.template`) | DPT-Packed Banking Trojan, Payment Phish & SMS/Notification RAT |
| **Package / Namespace** | `net.cobalt.note.app` ([manifest](evidence/stage1/AndroidManifest.xml)) | `ayc.npxpndk.oyjnxuesz` / `com.veltrix.documents.*` ([manifest](evidence/stage2/AndroidManifest.xml)) |
| **Size & SDK** | `11,777,020` bytes (`minSdk 24`, `targetSdk 36`) | `11,232,709` bytes (`minSdk 23`, `targetSdk 36`; container `assets/qod10nsx.zip`, `10.55 MB`) |
| **SHA-256** ([hashes](evidence/hashes/sha256.txt)) | `b26d3de8cd939b6441b4218da50c7f91437ea104a76cf11a72cf6be7ce3cb539` | `42f22ca90d106b59dee88b35f63f22162b3f80518a416a5efee53c2fa96ed3d0` |
| **Signing Certificate** | `CN=np, OU=np, O=np, L=南京, ST=江苏, C=中国` — **999-year validity** (`2021-04-25` to `3020-08-26`, [`signature.txt`](evidence/stage1/signature.txt)) | `CN=editor` — **100-year validity** (`2016-01-10` to `2115-12-17`, [`signature.txt`](evidence/stage2/signature.txt)) |
| **ZIP Timestamp Anomaly** | **Falsified per-entry dates** spanning `2019-03-26` to `2026-05-05` across 14 entries ([`zip_listing.txt`](evidence/stage1/zip_listing.txt)) | **Uniform build** stamped `2026-12-06 06:49` across 1,194 entries ([`zip_listing.txt`](evidence/stage2/zip_listing.txt)); Gradle `8.13` / Kotlin `2.0.21` ([metadata](evidence/stage2/kotlin-tooling-metadata.json)) |

---

## Inside the Malware's Playbook

### 1. 99.85% Manifest Bloat & Parser-Crashing AXML (`56.86 MB` → `82.49 KB`)
- Over **83%** of Stage 1's uncompressed archive (`56,866,403` of `68,413,009` bytes) is a deliberately weaponized `AndroidManifest.xml` made of **948 AXML chunks**, injected invalid chunk types (`0xd334`, `0x874e`, `0x7fbc`, `0x1111`, `382`/`383`), a **corrupt leading `STRING_POOL`**, and a trailing fake `PK` (`0x4b50`) block.
- This crashes `apksigner` (`Multiple string pools not supported`) and triggers `aapt` warnings ([`badging.txt`](evidence/stage1/badging.txt), [`signature.txt`](evidence/stage1/signature.txt)). Stripping the junk via [`scripts/reconstruct_manifest.py`](scripts/reconstruct_manifest.py) shrinks the binary manifest by **99.85%** (`82,492` bytes) and reveals **157 decoy privileged OS permissions** (`MANAGE_USERS`, `MONITOR_INPUT`, `DUMP`, `WRITE_APN_SETTINGS`) hiding just **6 functional permissions**, plus **80 disabled `.internal.C_*` decoy components** inside `classes2.dex` ([`dex_classes.txt`](evidence/stage1/dex_classes.txt)).
- *Deep dive:* [`docs/APK_ANALYSIS.md#31`](docs/APK_ANALYSIS.md#31-stage-1-netcobaltnoteapp--157-decoy-vs-6-functional-permissions)

### 2. Two-Layer `CRLX v1 → SVLT v2` XOR Vault & Resource Path Shimming
- Stage 1 embeds Stage 2 (`payload/sad2s.apk`) and its HTML/JS assets inside `assets/qod10nsx.zip` (`10,551,804` bytes) under a nested two-key repeating XOR stream ([`C0294a.java`](evidence/stage1/decompiled/p031r/C0294a.java), [`C0295b.java`](evidence/stage1/decompiled/p031r/C0295b.java)) keyed from manifest metadata (`vault_payload_key`, `vault_payload_asset`):
  - **Outer layer (`CRLX v1`):** `keyA = SHA-256(vault_key || "|crlx-v1")`, `keyB = IV1`
  - **Inner layer (`SVLT v2`):** `keyA = vault_key`, `keyB = IV2`
- At runtime, `StartupModel` hashes `.payload-id = SHA-256(vault_key || asset_name || lastUpdateTime)` and atomically swaps `staging → active → obsolete` under `<cacheDir>/shell-runtime/`, while [`R73426eab.java`](evidence/stage1/decompiled/net/cobalt/note/app/rcompat/R73426eab.java) transparently rewrites obfuscated resource paths (`res/9w.png` → randomized `cmncmawos/...png`).
- *Deep dive:* [`docs/APK_ANALYSIS.md#41`](docs/APK_ANALYSIS.md#41-bootstrapping--vault-cryptanalysis-startupmodel--c0299f--c0295b--c0294a) · *Decryptor:* [`scripts/decrypt_payload.py`](scripts/decrypt_payload.py)

### 3. 32-Language Commercial Fake Play Store Shell & 7-Tap Developer Backdoor
- [`SearchMessageUtils.java`](evidence/stage1/decompiled/net/cobalt/note/app/SearchMessageUtils.java) presents an offline-rendered **"Google Play — Update Available"** WebView (`appassets[.]shelltemplate[.]internal/`) displaying Stage 2's icon/label, a fabricated **`4.7★` rating (`3.12M reviews`)**, light/dark theme matching, and a fake determinate progress bar (`5% → 92%` every `650 ms`; [`install-state.js`](evidence/stage1/vault/shared/install-state.js)).
- Evidence points directly to a turnkey commercial dropper framework (`com.shell.template`): [`upgrade-template/i18n.js`](evidence/stage1/vault/upgrade-template/i18n.js) and [`i18n-runtime.js`](evidence/stage1/vault/shared/i18n-runtime.js) support **32 languages/locales** (`en`, `hi`, `bn`, `zh`, `zh-tw`, `es`, `ar`, `ja`, `ru`, etc.) with Simplified Chinese developer comments (`// 多语言配置文件`, `[壳通信]`, `入队事件`) across JS and decompiled Java logs.
- **Hidden Backdoor:** Tapping the app logo **7 times within 4 seconds** emits `debug.entry.tap` over `ShellWebChannel`, unlocking [`CalendarProvider`](evidence/stage1/decompiled/net/cobalt/note/app/CalendarProvider.java) (manual debug installer & APK exporter) and [`SecureRepository`](evidence/stage1/decompiled/net/cobalt/note/app/SecureRepository.java) (live `ShellStats` config & outbox queue editor).
- *Deep dive:* [`docs/APK_ANALYSIS.md#42`](docs/APK_ANALYSIS.md#42-routing--hidden-debug-entry-points-startupmodel--searchmessageutils--calendarprovider--audioprovider) & [`#43`](docs/APK_ANALYSIS.md#43-fake-google-play-updater-ui--shellwebchannel-bridge)

### 4. Dead-TUN `BlockingVpnService` Blackhole & OEM-Branched Install Spoofing
- When the victim clicks *"Update"*, [`UploadModel.java`](evidence/stage1/decompiled/net/cobalt/note/app/UploadModel.java) (`BlockingVpnService`) creates a **`10.99.0.1/32` (`0.0.0.0/0`) TUN interface** whose descriptor (`f600c`) is **never read or written** — functioning as a selective network kill-switch rather than a proxy.
- In `global` mode ([`vault-config.json`](evidence/stage1/vault/vault-config.json)), it exempts WebView/Chrome (`6` packages + active provider), **14 chat apps** (WhatsApp, Telegram, Signal, Messenger, etc. in [`AbstractC0365a.java`](evidence/stage1/decompiled/p033s/AbstractC0365a.java)) so the victim notices no disruption, and Stage 1/2 — **starving Google Play Protect, GMS, and AV engines of connectivity** while sideloading, then tearing itself down cleanly once installed.
- Install execution branches by OEM: **Xiaomi/MIUI** uses a custom FileProvider `ACTION_VIEW` handoff ([`NotificationClient.java`](evidence/stage1/decompiled/net/cobalt/note/app/NotificationClient.java)), while **standard AOSP** opens a `PackageInstaller.Session` with spoofed `https://play.google.com/store` originating/referrer URIs and [`LaunchFix.java`](evidence/stage1/decompiled/p004c/LaunchFix.java) reflection (`setInstallReason(4)`, `setRequireUserAction(2)` on Android 12+).
- *Deep dive:* [`docs/APK_ANALYSIS.md#44`](docs/APK_ANALYSIS.md#44-blockingvpnservice-uploadmodel--selective-network-blackhole-not-a-proxy-tunnel) & [`#45`](docs/APK_ANALYSIS.md#45-install-coordinator-state-machine--oem-bypass-c0015e-c0024n-c0019i-runnablec0017g-c0254n)

### 5. Stealth Stage 2: `dpt-shell`, Launcher Hiding, Masqueraded Provider & SOCKS5
- `sad2s.apk` hides from the Android launcher by replacing `CATEGORY_LAUNCHER` with **`CATEGORY_INFO`** on `SplashActivity` (requiring Stage 1's explicit `Intent` to open) and marks **`android:excludeFromRecents="true"`** on all **14 Activities** ([`evidence/stage2/AndroidManifest.xml`](evidence/stage2/AndroidManifest.xml)).
- Its true DEX logic sits encrypted inside `assets/meta/shard.cfg` (`7.45 MB`, Shannon entropy **`8.000`**), unpacked in memory by `luoyesiqiu/dpt-shell` (`lib830f622c2304076e.so` across `arm`, `arm64`, `x86`, `x86_64` using `bytehook` PLT hooks and anti-Frida checks; [`dpt_stub/`](evidence/stage2/dpt_stub/)).
- It also bundles `lib/arm64-v8a/libhev-socks5-server.so` (`183 KB`, `heiher/hev-socks5-server` proxy binary) and `androidx.graphics.drawable.roboto.provider.MeProvider` — a custom `ContentProvider` masquerading under an AndroidX graphics/font namespace (`initOrder="0"`).
- *Deep dive:* [`docs/APK_ANALYSIS.md#51`](docs/APK_ANALYSIS.md#51-dpt-native-shell-luoyesiqiudpt-shell--unpacking-boundary) & [`#53`](docs/APK_ANALYSIS.md#53-persistence-local-data-stores-c2--unresolved-native-libraries) · *Scanner:* [`scripts/hunt_packed_dex.py`](scripts/hunt_packed_dex.py)

### 6. "₹1 Refundable Fee" Bait-and-Switch Phishing & SMS/Notification Spyware
- **17 decoded layout XMLs** ([`evidence/stage2/layouts/`](evidence/stage2/layouts/)) replicate MoRTH / NIC / Digital India branding (tricolor header, fake `"2.4Cr+ Challans Paid"` / `"31Cr+ Vehicles"` metrics, pre-checked terms) to harvest `+91` phone numbers and vehicle plates before pitching a **"₹1 refundable owner verification fee"** ([`dialog_payment_prompt.xml`](evidence/stage2/layouts/dialog_payment_prompt.xml)).
- Inside [`activity_payment_method.xml`](evidence/stage2/layouts/activity_payment_method.xml), hidden banners (`upi_warning_banner` and `card_warning_banner`) dynamically claim *"NPCI UPI servers are experiencing high load"* or *"Bank card servers are down"* to **coerce victims into submitting both Card details (`PAN`, `Name`, `Expiry`, `CVV`) and UPI PINs** via a custom numeric keypad ([`activity_upi_pin.xml`](evidence/stage2/layouts/activity_upi_pin.xml)), reinforced by `"Invalid Card Details"` / `"Incorrect UPI PIN"` retry loops and a `"App Server Temporarily Down"` 5-second WebView redirect.
- Background spyware components (`BootReceiver` with `directBootAware`, `SyncForegroundService`, `SmsReceiver`, `MyNotificationListener`, hidden sync adapter `com.veltrix.documents.sync`, and Room/SQLite queue [`sms_v2_outbox.db`](evidence/stage2/res_xml/backup_rules.xml)) steal SMS OTPs and banking notifications toward **Firebase `ghostx-panel`**.
- *Deep dive:* [`docs/APK_ANALYSIS.md#52`](docs/APK_ANALYSIS.md#52-complete-end-to-end-phishing-ui-flow-verified-from-17-layout-xmls) & [`#53`](docs/APK_ANALYSIS.md#53-persistence-local-data-stores-c2--unresolved-native-libraries)

### 7. Passive OSINT Reality Check (`taild916b9[.]ts[.]net` & `ghostx-panel`)
- Passive CT (`certspotter`) and DoH (`dns.google`) lookups uncovered sibling nodes **`apperst[.]taild916b9[.]ts[.]net`** and **`reappdev[.]taild916b9[.]ts[.]net`** alongside `reappget` (with `reappdev` minted the exact day of analysis, `2026-12-06`). All resolve to shared **NetActuate / HostVirtual** Funnel edge relays rather than actor origin servers — meaning IP blocks miss the operator, and abuse takedowns must target tailnet `taild916b9`. (Assessment 2026-12-06; pass-4 recheck 2026-12-14 in [`docs/INFRASTRUCTURE.md`](docs/INFRASTRUCTURE.md) §7: `reappget`/`apperst` now return no DNS record, and three new tailnet nodes were minted 2026-12-07–13.)
- Embedded Firebase parameters (`ghostx-panel`, sender `407145950785`, client API key `AIzaSyB2e...`; [`strings.xml`](evidence/stage2/strings.xml)) are standard public Android client identifiers rather than leaked backend secrets; any dynamic HTTP C2 URLs (`app_config/network.baseUrl`) remain inside encrypted `shard.cfg`.
- *Deep dive:* [`docs/INFRASTRUCTURE.md`](docs/INFRASTRUCTURE.md) · *IOCs:* [`iocs/iocs.txt`](iocs/iocs.txt)

---

## Two-Stage Architecture at a Glance

```text
SMS Lure (INR 2,000 traffic fine)
  └─ hxxps://shorturl[.]ly/Mparivahaan-Live
       └─ hxxps://reappget[.]taild916b9[.]ts[.]net/s/YIIWXxsuqmVNWgUb
            └─ Mparivahan_NextGen.apk         [Stage 1: net.cobalt.note.app Dropper]
                 ├─ 56.86 MB malformed AXML manifest (99.85% junk chunks; rebuilt via reconstruct_manifest.py)
                 ├─ CRLX v1 -> SVLT v2 XOR decrypt (key in manifest -> sad2s.apk + 32-lang fake Play UI)
                 ├─ BlockingVpnService (10.99.0.1/32 dead TUN blackholing Play Protect / GMS / AVs)
                 ├─ Unknown Sources + Xiaomi/AOSP PackageInstaller -> explicit launch of SplashActivity
                 └─ payload/sad2s.apk         [Stage 2: ayc.npxpndk.oyjnxuesz DPT Payload]
                      ├─ luoyesiqiu/dpt-shell (4-ISA lib830f622c2304076e.so -> 7.45 MB shard.cfg)
                      ├─ 17 phishing layouts (₹1 verify fee -> Card PAN/CVV + UPI PIN coercion loops)
                      ├─ SmsReceiver (sms_v2_outbox.db) + MyNotificationListener + BootReceiver
                      └─ Firebase ghostx-panel (FCM/RTDB/Firestore) + libhev-socks5-server.so
```

See the full Mermaid component architecture and 17-screen phishing flow diagrams in [`docs/APK_ANALYSIS.md#2-two-stage-architecture`](docs/APK_ANALYSIS.md#2-two-stage-architecture) and [`docs/APK_ANALYSIS.md#52-complete-end-to-end-phishing-ui-flow-verified-from-17-layout-xmls`](docs/APK_ANALYSIS.md#52-complete-end-to-end-phishing-ui-flow-verified-from-17-layout-xmls).

---

## Repository Structure

```text
.
├── README.md                          # Repository overview, highlights & documentation navigation
├── LICENSE                            # MIT for original docs/scripts (excludes sample & verbatim attacker assets in evidence/)
├── SECURITY.md                        # Safe-handling policy & artifact retention notice
├── requirements.txt                   # Python deps for scripts/ (androguard, loguru)
├── .gitignore                         # Excludes work/, unpacked .dex/.so/.bin/.cfg; keeps samples/Mparivahan_NextGen.apk
├── samples/
│   └── Mparivahan_NextGen.apk         # Supplied Stage 1 dropper sample (SHA-256 b26d3de8...)
├── docs/
│   ├── APK_ANALYSIS.md                # Deep Stage 1 & Stage 2 reverse engineering report
│   └── INFRASTRUCTURE.md              # Passive CT/DNS/RDAP OSINT, exposure review & GhostX attribution
├── iocs/
│   └── iocs.txt                       # Defanged IOCs (URLs, hashes, certs, Firebase IDs, paths, pivots)
├── scripts/
│   ├── reconstruct_manifest.py        # Strips injected AXML blocks from Stage 1's 56.86 MB manifest -> clean XML
│   ├── decrypt_payload.py             # Reverses CRLX v1 -> SVLT v2 XOR stream from manifest key -> work/
│   ├── dex_inventory.py               # Enumerates DEX classes, methods, strings & IOCs via androguard
│   └── hunt_packed_dex.py             # Measures Stage 2 DPT asset entropy & probes for DEX/zlib headers
└── evidence/                          # Static evidence (~1.3 MB total; vault HTML/JS: do not open in browser)
    ├── hashes/                        # MD5 / SHA-1 / SHA-256 of Stage 1, Stage 2, and qod10nsx.zip
    ├── stage1/
    │   ├── AndroidManifest.xml        # Reconstructed Stage 1 manifest (596 lines, 163 permissions)
    │   ├── badging.txt                # aapt badging output (showing unknown AXML block 382/383 warnings)
    │   ├── signature.txt              # apksigner AXML error + keytool X.509 cert (CN=np, Nanjing/Jiangsu, 2021–3020)
    │   ├── zip_listing.txt            # Stage 1 ZIP listing with falsified timestamps (2019–2026)
    │   ├── dex_classes.txt            # Stage 1 DEX counts (classes.dex: 479 classes; classes2.dex: 80 decoy classes)
    │   ├── ioc_hits.txt               # Regex IOC scan from Stage 1 DEX strings
    │   ├── vault/                     # Decoded 32-language fake Play UI & vault-config.json (Google_Play.png omitted: binary)
    │   └── decompiled/                # Sanitized Stage 1 custom Java classes (net.cobalt.note.app + helpers)
    └── stage2/
        ├── AndroidManifest.xml        # Decoded Stage 2 manifest (18 permissions, com.veltrix.documents.*)
        ├── badging.txt                # aapt badging summary for sad2s.apk
        ├── signature.txt              # keytool X.509 cert (CN=editor, 2016–2115)
        ├── zip_listing.txt            # sad2s.apk ZIP inventory (1,194 entries, uniform 2026-12-06 06:49)
        ├── strings.xml                # Decoded resource strings (ghostx-panel Firebase & payment copy)
        ├── kotlin-tooling-metadata.json
        ├── firebase_common_keep.xml   # Keeps ghostx-panel Firebase strings across resource shrinking
        ├── res_xml/                   # backup_rules.xml (sms_v2_outbox.db), authenticator/sync_adapter.xml
        ├── layouts/                   # 17 phishing & payment-harvesting layout XMLs
        └── dpt_stub/                  # Sanitized 6-class DPT loader stub (ayc.npxpndk.oyjnxuesz.shell.*)
```

---

## Reproducing Static Analysis & Passive OSINT

Inside an **isolated, offline** analysis environment (`python3` + deps from [`requirements.txt`](requirements.txt): `pip install -r requirements.txt`), run the scripts from repo root against [`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk) (`work/` is gitignored; outputs overwrite existing files):

```bash
# 1. Strip injected AXML junk chunks from Stage 1's 56.86 MB manifest -> work/stage1_AndroidManifest.xml
python3 scripts/reconstruct_manifest.py

# 2. Extract manifest key & peel CRLX v1 -> SVLT v2 layers -> work/payload_unzip/payload/sad2s.apk
python3 scripts/decrypt_payload.py

# 3. Inventory Stage 1 DEX classes, strings & regex IOCs -> work/{dex_classes,dex_strings,ioc_hits}.txt
python3 scripts/dex_inventory.py

# 4. Measure Stage 2 DPT asset entropy & probe for plain/XOR DEX headers or zlib streams
python3 scripts/hunt_packed_dex.py
```

- **Passive Monitoring Commands:** To re-query Certificate Transparency (`certspotter`), Google DoH, and URLScan passive indexes without touching attacker hosts, see [`docs/INFRASTRUCTURE.md#6-passive-monitoring-reproduction`](docs/INFRASTRUCTURE.md#6-passive-monitoring-reproduction).
- **Dynamic Unpacking (Next Step):** Air-gapped Frida hooking instructions targeting `JniBridge.cbde` / `DexPathList.makeDexElements` to recover `shard.cfg`'s runtime DEX are outlined in [`docs/APK_ANALYSIS.md#6-reproducing-static-analysis--next-dynamic-steps`](docs/APK_ANALYSIS.md#6-reproducing-static-analysis--next-dynamic-steps).

---

## Scope, Limitations & Responsible Reporting

- **Dynamic DEX Unpacking Not Performed:** Stage 2 (`sad2s.apk`) seals its primary application bytecode inside `assets/meta/shard.cfg` (`7.45 MB`, entropy `8.000`) via `luoyesiqiu/dpt-shell`, and static unpacking with `nitanmarcel/dpt-unpacker` fails (`decrypted shell config isn't UTF-8`). All Stage 2 findings in [`docs/APK_ANALYSIS.md`](docs/APK_ANALYSIS.md) come strictly from verified static artifacts (manifest, 17 decoded layouts, XML configs, resources, DPT stub Java, and `libhev-socks5-server.so` ELF exports).
- **Zero Active Probing:** No attacker shortlinks, Tailscale Funnel hosts, Firebase RTDB/Firestore/Storage endpoints, or URLScan leads were fetched or probed. Abuse points of contact for **Google Firebase**, **Tailscale (`taild916b9`)**, **`shorturl[.]ly`**, and **CERT-In** are listed in [`docs/INFRASTRUCTURE.md#5-rules-of-engagement--actionable-reporting-channels`](docs/INFRASTRUCTURE.md#5-rules-of-engagement--actionable-reporting-channels) and [`SECURITY.md`](SECURITY.md#reporting-active-infrastructure).

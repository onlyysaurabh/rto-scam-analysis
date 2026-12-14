# Deep Technical Analysis — `Mparivahan_NextGen.apk` → `sad2s.apk`

**Scope:** Complete static reverse engineering of Stage 1 (`Mparivahan_NextGen.apk`) and Stage 2 (`sad2s.apk`), focusing on **two-stage architecture**, **permission analysis**, and **end-to-end execution/UI/network control flows**.
**Method:** Pure static analysis (chunk-level AXML reconstruction, cryptanalysis of the CRLX/SVLT payload container, DEX decompilation via JADX & Androguard, resource/layout inspection, ELF inspection). **Zero sample execution and zero live C2 interaction.**

> [!WARNING]
> Do not install or run [`../samples/Mparivahan_NextGen.apk`](../samples/Mparivahan_NextGen.apk) or unpacked `sad2s.apk` outside an isolated, non-routed sandbox. Passive infrastructure context and abuse channels are documented separately in [`INFRASTRUCTURE.md`](INFRASTRUCTURE.md) and [`../iocs/iocs.txt`](../iocs/iocs.txt).

---

## 0. Incident Trigger & End-to-End Walkthrough ("What Does It Actually Do?")

### 0.1 Initial Phishing Message & Download Chain

The incident began with a spoofed traffic-fine SMS (defanged below):

```text
Jio Alert : SPAM
Traffic Notice: Your Vehicle <REDACTED> has been fined INR 2,000 for jumping a red light View: hxxps://shorturl[.]ly/Mparivahaan-Live
```

1. Tapping `hxxps://shorturl[.]ly/Mparivahaan-Live` redirects to `hxxps://reappget[.]taild916b9[.]ts[.]net/s/YIIWXxsuqmVNWgUb`.
2. That Tailscale Funnel staging page serves [`../samples/Mparivahan_NextGen.apk`](../samples/Mparivahan_NextGen.apk) (`11.77 MB`), masquerading as India's official **mParivahan NextGen** RTO application.

### 0.2 Chronological Execution Flow on a Victim's Device

| Step | Stage | What the Victim Sees | What the Malware Does Under the Hood |
|---|---|---|---|
| **1** | Stage 1 Launch | Taps the fake `Mparivahan NextGen` icon; brief dark splash screen (`StartupModel`). | Decrypts `assets/qod10nsx.zip` (`CRLX v1 -> SVLT v2`) using `vault_payload_key` from its corrupted 56.86 MB manifest, staging `sad2s.apk` and HTML/JS assets under `<cacheDir>/shell-runtime/active`. |
| **2** | Store Pretext | A fake **Google Play — "Update Available"** page (`SearchMessageUtils` WebView) showing the app icon, `"4.7"` rating (`3.12M reviews`), and an `"Update"` button. | Reads `vault-config.json` (`launch.mode: child`, `install.spoofStore: true`, `vpn.mode: global`); checks whether `ayc.npxpndk.oyjnxuesz` is installed yet. |
| **3** | VPN Consent | Taps `"Update"`; Android pops up a standard **VPN connection request** while the fake Play screen stays visible (`"Updating…"`). | `C0024n` (`req 7201`) -> `UploadModel` starts a `10.99.0.1/32` (`0.0.0.0/0`) dead TUN blackhole: exempts browsers, 14 chat apps, and Stage 1/2 while starving Play Protect, GMS, and AVs of network access. |
| **4** | Sideload Grant | Prompted to toggle **"Allow from this source"** in Android Settings if not already granted. | `WidgetFragment` (`req 7202` -> internal `6101`) launches `ACTION_MANAGE_UNKNOWN_APP_SOURCES` and polls until `canRequestPackageInstalls()` returns `true`. |
| **5** | Silent/Spoofed Install | Fake Play installer animation ticks smoothly from `5%` toward `92%` (`startFakeProgress` every 650 ms) + system `"Update Mparivahan NextGen?"` confirmation. | On **Xiaomi/MIUI** (`C0248h`), fires `ACTION_VIEW` via `NotificationClient` FileProvider (`req 7204`). On **standard Android**, opens `PackageInstaller.Session` with spoofed `play.google.com` originating/referrer URIs (`LaunchFix` + `BaseSupport`, `req 7203`). |
| **6** | Pivot & Cleanup | Progress hits `100%`; app seamlessly opens the **mParivahan** splash screen (`SplashActivity`). | `BaseSupport` / `MainHandler` stops `UploadModel` blackhole (`C0125c.m127e`), restoring connectivity, and `C0049i.m99i()` fires an explicit Intent to Stage 2 (hidden from launcher via `category.INFO`). |
| **7** | Native Unpack | MoRTH/Digital India splash (`"INITIALISING..."`) leads into `"Check Your Challan"`. | `ProxyComponentFactory` / `ProxyApplication` load 4-ISA `lib830f622c2304076e.so` (`dpt-shell`), hook ART/dlopen via `bytehook`, and unseal `assets/meta/shard.cfg` (`7.45 MB`) into memory via `DexPathList.makeDexElements`. |
| **8** | Phishing Funnel | Victim enters `+91` mobile + vehicle reg -> `"₹1 refundable verification fee"` -> **Card** (`PAN/Name/Expiry/CVV`) and/or **UPI PIN** entry -> repeated `"Invalid Card"` / `"Incorrect UPI PIN"` loops -> fake receipt -> `"App Server Down"` 5s countdown redirect to `ChallanWebActivity`. | Harvests full payment credentials and phone/vehicle PII across 17 layouts; dynamic `upi_warning_banner` / `card_warning_banner` coerce victims into entering *both* Card and UPI PINs while stalling discovery. |
| **9** | Background RAT/Spy | Victim waits or closes the app (`excludeFromRecents="true"` hides every Activity). | `BootReceiver` (`directBootAware`), `SyncForegroundService`, `MyMessagingService`, `SmsReceiver` (`sms_v2_outbox.db`), and `MyNotificationListener` steal incoming SMS OTPs and banking notifications, exfiltrate to `ghostx-panel` Firebase/dynamic C2, and retain `libhev-socks5-server.so`. |

---

## 1. Sample Summary & Build Metadata

| Attribute | Stage 1 Dropper (`Mparivahan_NextGen.apk`) | Stage 2 Payload (`payload/sad2s.apk`) |
|---|---|---|
| **Classification** | Dropper / Fake Updater Shell (`com.shell.template`) | Credential / Banking Trojan + SMS/Notification Spyware (DPT-packed) |
| **App Label** | `Mparivahan NextGen` | `Mparivahan NextGen` |
| **Package Name** | `net.cobalt.note.app` | `ayc.npxpndk.oyjnxuesz` (internal component namespace: `com.veltrix.documents.*`) |
| **Version / SDK** | `1.0` (`versionCode=1`), `minSdk=24`, `targetSdk=36` | `1.0` (`versionCode=2`), `minSdk=23`, `targetSdk=36` |
| **File Size** | `11,777,020` bytes | `11,232,709` bytes (CRLX/SVLT container `assets/qod10nsx.zip`, `10,551,804` bytes) |
| **SHA-256** | `b26d3de8cd939b6441b4218da50c7f91437ea104a76cf11a72cf6be7ce3cb539` | `42f22ca90d106b59dee88b35f63f22162b3f80518a416a5efee53c2fa96ed3d0` |
| **SHA-1** | `9bbd5a13687b0704fb656d6e738e1d92832b088a` | `1404c2ff82c726e6754ee6c10b49992e5f839d79` |
| **MD5** | `0a0d0c26b8f88f34651cba3559e4c2f2` | `e78b791a32c0fb5edcdaf63379200964` |
| **Signer Identity** | `CN=np, OU=np, O=np, L=南京, ST=江苏, C=中国` (`2021-04-25` – `3020-08-26`, `KEY3_KEY.RSA`) | `CN=editor` (`2016-01-10` – `2115-12-17`, `FORCE_DY.RSA`) |
| **Cert SHA-256** | `49:26:82:F8:77:60:7E:E9:9D:F2:DD:D2:BD:59:53:FD:72:7B:DF:6E:19:D3:97:DE:9D:BB:AF:D5:82:BC:AD:75` | `62:15:F0:0B:AA:4B:F1:8B:AB:57:92:FC:79:6B:FC:55:55:91:72:40:F1:4F:7C:7E:67:2D:95:68:88:D7:5C:96` |
| **Build / Obfuscation** | Corrupted `56.86 MB` AXML manifest, ProGuard/R8 shrinking + `R73426eab` resource-path shim | Gradle `8.13` / Kotlin `2.0.21` (`kotlin-tooling-metadata.json`), `dpt-shell` native packer (`arm`, `arm64`, `x86`, `x86_64`) |
| **ZIP Timestamps** | Falsified (`2019-03-26` to `2026-05-05` across 14 entries) | Uniform build (`2026-12-06 06:49` across 1,194 entries) |

---

## 2. Two-Stage Architecture

The campaign decouples **dropper evasion and social-engineered sideloading** (Stage 1) from **credential theft, SMS/notification interception, and Firebase C2** (Stage 2). Stage 1 acts as an obfuscated dropper framework (`com.shell.template.*`, repackaged under `net.cobalt.note.app`) that stores an encrypted container (`assets/qod10nsx.zip`) and uses an embedded **fake Google Play "Update Available"** WebView screen to persuade the victim through VPN authorization, `Unknown Sources` approval, and Stage 2 installation.

```mermaid
flowchart TD
    S0["Smishing SMS (INR 2,000 traffic fine)\nshorturl[.]ly -> reappget[.]taild916b9[.]ts[.]net"] --> S1A

    subgraph Stage1["Stage 1: Mparivahan_NextGen.apk (net.cobalt.note.app)"]
        S1A["StartupModel (MAIN/LAUNCHER Router)"] -->|"Decrypt CRLX v1 -> SVLT v2\n(C0295b / C0294a)"| S1B["Vault Unpack & Atomic Swap\n&lt;cacheDir&gt;/shell-runtime/active"]
        S1B -->|"launch.mode=child\ncompletionPolicy=OPEN_TARGET"| S1C["SearchMessageUtils (Fake Google Play WebView)\nappassets[.]shelltemplate[.]internal/"]
        S1C -->|"ShellWebChannel JS->Native\ninstall.request"| S1D["C0015e / C0019i Install FSM"]
        S1D -->|"1. vpn.mode=global"| S1E["UploadModel (BlockingVpnService)\n10.99.0.1/32 dead TUN blackhole"]
        S1D -->|"2. canRequestPackageInstalls == false"| S1F["WidgetFragment\nMANAGE_UNKNOWN_APP_SOURCES (6101)"]
        S1D -->|"3a. Xiaomi / MIUI (C0248h)"| S1G["NotificationClient FileProvider / Downloads\nACTION_VIEW Intent"]
        S1D -->|"3b. Standard AOSP"| S1H["C0254n + LaunchFix\nPackageInstaller.Session (spoofStore=true)"]
        S1H --> S1I["BaseSupport / MainHandler\nSTATUS_SUCCESS & Stop UploadModel"]
        S1C -.->|"7x tap on app-logo-main within 4s\n(debug.entry.tap)"| S1J["CalendarProvider (Debug UI) ->\nSecureRepository (ShellStats UI) & SystemFactory (Job 7101)"]
    end

    S1I -->|"C0049i.m99i Explicit Intent\n(ayc.npxpndk.oyjnxuesz / com.veltrix.documents.SplashActivity)"| Stage2

    subgraph Stage2["Stage 2: sad2s.apk (ayc.npxpndk.oyjnxuesz, DPT-packed)"]
        S2A["ProxyComponentFactory + ProxyApplication\nLoad &lt;dataDir&gt;/dpt-libs/&lt;isa&gt;/lib830f622c2304076e.so"] -->|"JNI_OnLoad + JniBridge.cbde\nUnpack shard.cfg / manifest.cfg / values.dat"| S2B["Real Dalvik/ART App Code\nInjected via DexPathList.makeDexElements"]
        S2B -->|"UI Flow (17 XMLs)"| S2C["SplashActivity -> SignInActivity -> INR 1 Prompt\n-> PaymentMethodActivity -> Card/UPI Phish Loop -> WebView Redirect"]
        S2B -->|"Background Spyware & C2"| S2D["SmsReceiver + MyNotificationListener\n+ BootReceiver + SyncForegroundService + MyMessagingService"]
        S2D --> S2E["Firebase C2 (ghostx-panel RTDB/FCM/Firestore)\n& Local Room/SQLite (sms_v2_outbox.db)"]
        S2B -.->|"lib/arm64-v8a/libhev-socks5-server.so"| S2F["HEV SOCKS5 Server (JNI_OnLoad)\nRuntime Config Unresolved Statically"]
    end
```

### 2.1 Stage 1 Component Map (`net.cobalt.note.app`)

Reconstructed manifest [`../evidence/stage1/AndroidManifest.xml`](../evidence/stage1/AndroidManifest.xml) contains **1 Application**, **11 real app components**, and **80 disabled decoy components** (`20` Activities, `20` Services, `20` Receivers, `20` Providers under `.internal.C_*` matching `classes2.dex`):

| Manifest Class | Type | Decompiled Source / Real Role |
|---|---|---|
| `net.cobalt.note.app.SimpleAdapter` | `Application` | Holds lazy-initialized DI container (`p000a.C0001b`) via `StartupModel` / helpers |
| `net.cobalt.note.app.StartupModel` | `Activity` (`LAUNCHER`) | Entry point (`LaunchRouterActivity`); extracts/validates vault, checks child install state, routes to child or WebView |
| `net.cobalt.note.app.SearchMessageUtils` | `Activity` | Fake Google Play WebView host (`UpgradeActivity`) hosting `upgrade-template/index.html` over `ShellNativeBridge` |
| `net.cobalt.note.app.AudioProvider` | `Activity` | Remote WebView (`WebUrlActivity`) used only when `launch.mode = "accessibility-web"` and child Accessibility is enabled |
| `net.cobalt.note.app.CalendarProvider` | `Activity` | Native debug installer & APK export UI (`completionPolicy = STAY_ON_PAGE` or 7-tap debug trigger) |
| `net.cobalt.note.app.SecureRepository` | `Activity` | Hidden `ShellStats` debugger allowing manual edit of `apiUrl`/`jobId`/`jobName`, queue flushing, and test event submission |
| `net.cobalt.note.app.WidgetFragment` | `Activity` (`Theme.Translucent`) | Transparent helper (`UnknownSourcesPermission`) polling & requesting `ACTION_MANAGE_UNKNOWN_APP_SOURCES` (request code `6101`) |
| `net.cobalt.note.app.UploadModel` | `Service` (`BIND_VPN_SERVICE`) | `BlockingVpnService` — establishes a `10.99.0.1/32` (`0.0.0.0/0`) dead TUN blackhole during Stage 2 installation |
| `net.cobalt.note.app.SystemFactory` | `Service` (`BIND_JOB_SERVICE`) | Persisted `JobService` (`JobInfo` ID `7101`) uploading `ShellStats` outbox JSON events |
| `net.cobalt.note.app.BaseSupport` | `BroadcastReceiver` | Receives `net.cobalt.note.app.install.SESSION_INSTALL_RESULT` from `PackageInstaller`, triggers confirmation via `LaunchFix` or advances FSM |
| `net.cobalt.note.app.MainHandler` | `BroadcastReceiver` | Listens for `PACKAGE_ADDED` / `PACKAGE_REPLACED` (`scheme="package"`) to confirm child installation and tear down `UploadModel` |
| `net.cobalt.note.app.NotificationClient` | `ContentProvider` | Custom read-only `<cacheDir>` APK `ContentProvider` (`<package>.shell.fileprovider`) limited to subdirs `shell-runtime` and `debug-install` |
| `net.cobalt.note.app.rcompat.R73426eab` | Helper class | Asset/Resource path-rewriting shim mapping obfuscated paths (`res/9w.png` .. `res/yn.png` -> random paths) |

### 2.2 Stage 2 Component Map (`ayc.npxpndk.oyjnxuesz` / `com.veltrix.documents.*`)

Decoded [`../evidence/stage2/AndroidManifest.xml`](../evidence/stage2/AndroidManifest.xml) reveals **22 custom components** (plus standard AndroidX WorkManager, ProfileInstaller, Room, DataTransport, and Firebase providers/services):

- **DPT Wrapper Entry Points (`ayc.npxpndk.oyjnxuesz.shell.*`):** `ProxyComponentFactory` (`android:appComponentFactory`), `ProxyApplication` (`android:name`), `JniBridge`, `MainActivity` (`"dpt-shell seem not working."`). The last two are stub classes, not manifest components; `com.veltrix.documents.MainActivity` is the Activity counted below.
- **Phishing UI Activities (`14` under `com.veltrix.documents.*`, all marked `android:excludeFromRecents="true"`):**
  - `SplashActivity` (`exported="true"`, `<action android:name="android.intent.action.MAIN"/>` + `<category android:name="android.intent.category.INFO"/>` — **no `CATEGORY_LAUNCHER`**, keeping the app icon hidden from the drawer!).
  - `MainActivity`, `SignInActivity`, `PaymentMethodActivity`, `CardPaymentActivity`, `CardFailedActivity`, `UpIPinActivity`, `VerifyingUpiPinActivity`, `WrongUpiPinActivity`, `SuccessAnimationActivity`, `PaymentReceiptActivity`, `ChallanDetailActivity`, `ChallanWebActivity` (all `exported="true"`).
  - `TrampolineActivity` (`exported="false"`, `launchMode="singleInstance"`, `taskAffinity=""`, `Theme.Translucent.NoTitleBar`).
- **Receivers (`3` custom):**
  - `com.veltrix.documents.receiver.SmsReceiver` (`exported="true"`, `permission="BROADCAST_SMS"`, listens for `android.provider.Telephony.SMS_RECEIVED`).
  - `com.veltrix.documents.receiver.SmsSentReceiver` (`exported="false"`).
  - `com.veltrix.documents.receiver.BootReceiver` (`exported="true"`, `directBootAware="true"`, listens for `BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED`, `ACTION_POWER_CONNECTED`).
- **Services (`4` custom):**
  - `com.veltrix.documents.service.MyNotificationListener` (`exported="true"`, `permission="BIND_NOTIFICATION_LISTENER_SERVICE"`).
  - `com.veltrix.documents.service.SyncForegroundService` (`exported="false"`, `foregroundServiceType="remoteMessaging"`, `stopWithTask="false"`).
  - `com.veltrix.documents.service.PanelMessagingService` (`exported="false"`).
  - `com.veltrix.documents.fcm.MyMessagingService` (`exported="false"`, `com.google.firebase.MESSAGING_EVENT`).
- **Masqueraded Provider (`1` custom non-Firebase/AndroidX):**
  - `androidx.graphics.drawable.roboto.provider.MeProvider` (`authorities="androidx.graphics.drawable.roboto.permissioncheck"`, `exported="false"`, `initOrder="0"` — impersonates an AndroidX graphics/font package for early process initialization).

---

## 3. Permissions Audit & Risk Analysis

### 3.1 Stage 1 (`net.cobalt.note.app`) — 157 Decoy vs 6 Functional Permissions

Stage 1's manifest declares **163 `<uses-permission>` entries** and **20 custom signature `<permission>` definitions** (`net.cobalt.note.app.permission.p_*`, `protectionLevel="2"`), yet **157 `<uses-permission>` entries at the top of the manifest are pure decoys** — signature/privileged OS permissions an unprivileged app cannot obtain (e.g., `MANAGE_USERS`, `CREATE_USERS`, `INTERACT_ACROSS_PROFILES`, `READ_PRIVILEGED_PHONE_STATE`, `COPY_PROTECTED_DATA`, `WRITE_APN_SETTINGS`, `MANAGE_CA_CERTIFICATES`, `MONITOR_INPUT`, `DUMP`).

The **only functional permissions** declared at [`../evidence/stage1/AndroidManifest.xml#L180-L185`](../evidence/stage1/AndroidManifest.xml#L180-L185) (+ runtime/service capabilities) map directly to verified code paths:

| Permission / Capability | Declaration Type | Functional Code Justification | Security Impact |
|---|---|---|---|
| `REQUEST_INSTALL_PACKAGES` | Declared (Special App Access) | Checked & requested by [`WidgetFragment.java`](../evidence/stage1/decompiled/net/cobalt/note/app/WidgetFragment.java) (`canRequestPackageInstalls()`, `ACTION_MANAGE_UNKNOWN_APP_SOURCES`); triggers install of `payload/sad2s.apk`. | Enables sideloading of hidden Stage 2 banking trojan without Play Store vetting. |
| `VpnService` (`BIND_VPN_SERVICE` on `UploadModel`) | User-consented VPN prompt (`VpnService.prepare`) | [`UploadModel.java`](../evidence/stage1/decompiled/net/cobalt/note/app/UploadModel.java) opens a dead `10.99.0.1/32` (`0.0.0.0/0`) TUN interface (`f600c`) without forwarding packets. | **Selective internet kill-switch** denying network access to AVs, Play Protect, and GMS while exempting browsers, messaging apps, Stage 1, and Stage 2. |
| `QUERY_ALL_PACKAGES` | Declared (Normal / Play-restricted) | Used in [`UploadModel.m298b`](../evidence/stage1/decompiled/net/cobalt/note/app/UploadModel.java#L69-L93) (`getInstalledPackages(0)`) for `blacklist` mode and [`C0049i.m95d`](../evidence/stage1/decompiled/p004c/C0049i.java#L198-L216) to check if Stage 2 is installed. | Grants full package visibility for security-app detection and child launch verification. |
| `WRITE_EXTERNAL_STORAGE` (`maxSdkVersion="28"`) & implied `READ_EXTERNAL_STORAGE` | Declared (`<= Android 9`) | Used in [`C0125c.m128a`](../evidence/stage1/decompiled/p014h/C0125c.java#L84-L100) to export `sad2s.apk` into `Environment.DIRECTORY_DOWNLOADS` on pre-Android 10 devices (uses `MediaStore.Downloads` on API 29+). | Enables file-based APK export on older devices. |
| `RECEIVE_BOOT_COMPLETED` | Declared (Normal) | Required by [`C0269f.m307d`](../evidence/stage1/decompiled/p027p/C0269f.java#L272) for `.setPersisted(true)` on `JobInfo` ID `7101` (`SystemFactory` telemetry upload). | Preserves queued telemetry retry across reboots when `stats` is configured. |
| `INTERNET`, `ACCESS_NETWORK_STATE` | Declared (Normal) | `AudioProvider` WebView, fake Play updater `setBlockNetworkLoads(false)`, and `SystemFactory` connectivity check (`getActiveNetwork()`). | Allows remote phishing web pages and `ShellStats` HTTP reporting. |

### 3.2 Stage 2 (`ayc.npxpndk.oyjnxuesz`) — 18 Declared Permissions Mapped by Threat Capability

Decoded [`../evidence/stage2/AndroidManifest.xml#L3-L22`](../evidence/stage2/AndroidManifest.xml#L3-L22) declares **18 `<uses-permission>` entries** and **1 custom signature permission** (`com.veltrix.documents.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`). Unlike Stage 1, every permission in Stage 2 reflects active banking-trojan functionality:

| Capability Category | Permissions Declared | Manifest Components / Likely Purpose |
|---|---|---|
| **SMS / OTP Theft & Fraud Dispatch** | `RECEIVE_SMS`, `READ_SMS`, `RECEIVE_MMS`, `SEND_SMS` | `SmsReceiver` (`BROADCAST_SMS`), `SmsSentReceiver`, plus `backup_rules.xml` naming `sms_v2_outbox.db` & `sms_history_cursor_v2.xml` — full inbox harvesting, OTP capture, and operator-tasked SMS forwarding/sending. |
| **Telecom & SIM Identity** | `READ_PHONE_STATE`, `READ_PHONE_NUMBERS`, `CALL_PHONE` | SIM/line number correlation and automated USSD/call-forwarding manipulation (consistent with GhostX Cyble findings). |
| **Real-Time Notification Theft & Phishing Alerts** | `BIND_NOTIFICATION_LISTENER_SERVICE`, `POST_NOTIFICATIONS` | `MyNotificationListener` steals 2FA codes, banking alerts, and UPI transaction notifications even outside SMS; `POST_NOTIFICATIONS` supports persistent foreground services and phishing prompts on Android 13+. |
| **Survival & Anti-Doze Persistence** | `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_REMOTE_MESSAGING`, `WAKE_LOCK`, `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` | `BootReceiver` (`directBootAware`, triggered at `LOCKED_BOOT_COMPLETED`, `BOOT_COMPLETED`, and `ACTION_POWER_CONNECTED`) + `SyncForegroundService` (`stopWithTask="false"`) keep C2 sync alive across screen lock and reboots. |
| **Network & Push C2** | `INTERNET`, `ACCESS_NETWORK_STATE`, `com.google.android.c2dm.permission.RECEIVE` | Firebase Cloud Messaging (`MyMessagingService`), Firebase RTDB/Firestore/Storage (`ghostx-panel`), `ChallanWebActivity` WebView, and `libhev-socks5-server.so`. |
| **Manifest Hardening / Stealth** | *(Intentional omission)* | `SplashActivity` uses `android.intent.category.INFO` instead of `CATEGORY_LAUNCHER`, and all **14 Activities** set `android:excludeFromRecents="true"` and `android:usesCleartextTraffic="true"`. |

---

## 4. Stage 1 End-to-End Execution Flow (`Mparivahan_NextGen.apk`)

### 4.1 Bootstrapping & Vault Cryptanalysis (`StartupModel` → `C0299f` → `C0295b` / `C0294a`)

When the victim taps the fake app icon, [`StartupModel`](../evidence/stage1/decompiled/net/cobalt/note/app/StartupModel.java) initializes a dark-themed loading container (`LaunchRouterActivity`) and invokes `C0299f.m333d()` on `Dispatchers.IO`:

1. **Manifest Parameter Extraction ([`C0295b.m328d`](../evidence/stage1/decompiled/p031r/C0295b.java#L226-L265)):**
   Reads `<application>` `<meta-data>` entries `vault_payload_key` (`5QKa9iQB...E=` -> 32-byte key; full value only in the evidence manifest meta-data) and `vault_payload_asset` (`qod10nsx.zip`).
2. **Cache Binding & Integrity Check ([`C0299f.m334e`](../evidence/stage1/decompiled/p031r/C0299f.java#L292-L411)):**
   Computes `.payload-id = SHA-256(vault_key || asset_name || String(packageInfo.lastUpdateTime))`. If `<cacheDir>/shell-runtime/active` does not match `.payload-id`, it decrypts into `<cacheDir>/shell-runtime/staging` and atomically swaps `active` -> `obsolete` -> `staging` via `C0295b.m323a()`. Note `NotificationClient` exposes only `shell-runtime` and `debug-install` subpaths under `<cacheDir>`.
3. **CRLX v1 / SVLT v2 Stream Decryption ([`C0295b.m325e`](../evidence/stage1/decompiled/p031r/C0295b.java#L72-L100) & [`C0294a`](../evidence/stage1/decompiled/p031r/C0294a.java)):**
   `C0294a` implements a repeating two-key XOR stream (zero block cipher/AEAD):
   $$\text{plain}[i] = \text{cipher}[i] \oplus \text{keyA}[i \bmod |\text{keyA}|] \oplus \text{keyB}[i \bmod |\text{keyB}|]$$
   - **Outer layer (`CRLX`, ver `0x01`):** reads 12-byte IV1 (`074f50cd8ab37df5bf68803a`); sets `keyA = SHA-256(vault_key || "|crlx-v1")`, `keyB = IV1`.
   - **Inner layer (`SVLT`, ver `0x02`):** reads 12-byte IV2 (`2cd5f8e41a5931f498ef1741`); sets `keyA = vault_key`, `keyB = IV2`.
   - **Plaintext Stream:** standard ZIP archive (`payload/sad2s.apk`, `vault-config.json`, `upgrade-template/`, `shared/`), enforcing a 2 GB extraction cap and rejecting path traversal (`..`).
4. **Config & Archive Validation ([`C0297d`](../evidence/stage1/decompiled/p031r/C0297d.java) & [`C0299f`](../evidence/stage1/decompiled/p031r/C0299f.java#L252-L266)):**
   Parses strict allowlisted fields in [`vault-config.json`](../evidence/stage1/vault/vault-config.json) and verifies via `PackageManager.getPackageArchiveInfo()` that `payload/sad2s.apk`'s `packageName` (`ayc.npxpndk.oyjnxuesz`) equals `childPackageName` (aborting with `"Vault 配置与 child.apk 包名不一致"` on mismatch).

### 4.2 Routing & Hidden Debug Entry Points (`StartupModel` → `SearchMessageUtils` / `CalendarProvider` / `AudioProvider`)

From [`vault-config.json`](../evidence/stage1/vault/vault-config.json):
```json
{
  "childLauncherActivity": "com.veltrix.documents.SplashActivity",
  "childPackageName": "ayc.npxpndk.oyjnxuesz",
  "install": { "spoofStore": true },
  "launch": { "mode": "child" },
  "vpn": { "mode": "global" }
}
```

- **Optional Telemetry Initialization:** Before routing, if `vault-config.json` contains a `stats` object (`apiUrl`, `jobId`, `jobName` — omitted here), `C0269f.m305a()` schedules `SystemFactory` (`JobInfo` ID `7101`, 30s exponential backoff, `.setPersisted(true)`) to report `shell_opened` and install lifecycle JSON payloads containing full device metadata (`brand`, `model`, `androidVersion`, `sdkInt`, `abis`, `securityPatch`, `androidId`, `totalMemMb`, `storageCapacityMb`, display metrics).
- **Child Installed Check ([`C0049i.m100f` / `m101j`](../evidence/stage1/decompiled/p004c/C0049i.java#L417-L494)):**
  - If Stage 2 is **already installed**:
    - Under `"launch.mode": "child"` (this sample), `C0049i.m99i()` crafts an **explicit component Intent** targeting `ayc.npxpndk.oyjnxuesz` / `com.veltrix.documents.SplashActivity` with `CATEGORY_LAUNCHER` + `FLAG_ACTIVITY_NEW_TASK` (`268435456`) because Stage 2 intentionally lacks a `CATEGORY_LAUNCHER` intent-filter in its manifest and `getLaunchIntentForPackage()` would return `null`.
    - Under `"launch.mode": "accessibility-web"` (unused here), if Stage 2 holds an active `AccessibilityService`, Stage 1 launches [`AudioProvider`](../evidence/stage1/decompiled/net/cobalt/note/app/AudioProvider.java) (`WebUrlActivity`) directly against `launch.webUrl`.
  - If Stage 2 is **not installed**: Stage 1 launches [`SearchMessageUtils`](../evidence/stage1/decompiled/net/cobalt/note/app/SearchMessageUtils.java) (`UpgradeActivity`) to display the fake Google Play "Update Available" UI.
- **Hidden Developer Backdoor:** Tapping the app icon (`app-logo-main`) **7 times within 4 seconds** emits `debug.entry.tap` over the JS bridge ([`RunnableC0017g.java#L122-L142`](../evidence/stage1/decompiled/p002b/RunnableC0017g.java#L122-L142)), opening [`CalendarProvider`](../evidence/stage1/decompiled/net/cobalt/note/app/CalendarProvider.java) (native install debug controls, child APK exporter) and linking to [`SecureRepository`](../evidence/stage1/decompiled/net/cobalt/note/app/SecureRepository.java) (live `ShellStats` config/outbox editor).

### 4.3 Fake Google Play Updater UI & `ShellWebChannel` Bridge

`SearchMessageUtils` serves [`upgrade-template/index.html`](../evidence/stage1/vault/upgrade-template/index.html) using `WebViewAssetLoader`-style virtual origin checks (`appassets[.]shelltemplate[.]internal/upgrade-template/index.html`) with `ShellNativeBridge` attached as a `@JavascriptInterface` ([`C0377e`](../evidence/stage1/decompiled/p035t/C0377e.java)). Key UX features ([`app.js`](../evidence/stage1/vault/upgrade-template/app.js), [`install-state.js`](../evidence/stage1/vault/shared/install-state.js), [`shell-web-channel.js`](../evidence/stage1/vault/shared/shell-web-channel.js)):

- Dynamically populates `window.__SHELL_BOOTSTRAP__` with the child APK's icon/label (`PackageManager.getPackageArchiveInfo`), `"Update Available"`, fake `"4.7"` star rating & `"3.12M reviews"`, dark/light theme matching, and a `"More Info"` section listing *Internet access*, *Install unknown apps*, and *Storage access (Android 9 and below)*.
- Keeps the `"update-screen"` visible during initial `checking_vpn` / `vpn_permission_required` prompts (`isVpnPhase`) so VPN consent appears to be part of Play Store verification, flipping only the button text to `"Updating…"`.
- Past the VPN phase, switches to the `"installer-screen"` (`progress-indeterminate` / fake determinate progress bar running `startFakeProgress` every `650 ms` from `5%` up to `92%`, jumping to `100%` on `success` or returning to `"update-screen"` with `failure-message` on error).
- Bidirectional JSON protocol (`{type, payload}`):
  - **JS → Native:** `page.ready`, `install.request`, `debug.entry.tap`
  - **Native → JS:** `install.state` (`state`, `reason`, `message`) mapping error codes such as `vpn_request_failed`, `unknown_sources_permission`, `user_action_required`, `installer_blocked`, `signature_conflict`, `install_timeout`.

### 4.4 `BlockingVpnService` (`UploadModel`) — Selective Network Blackhole (Not a Proxy Tunnel)

> [!NOTE]
> **Critical Correction:** Unlike VPN-based traffic interceptors, Stage 1's `UploadModel` does **not** forward, proxy, decrypt, or read a single packet. Its internal log tag is literally `BlockingVpnService`.

In [`UploadModel.onStartCommand`](../evidence/stage1/decompiled/net/cobalt/note/app/UploadModel.java#L221-L236):
```java
VpnService.Builder builderAddRoute = new VpnService.Builder(this)
    .addAddress("10.99.0.1", 32)
    .addRoute("0.0.0.0", 0);
if (this.f602e == EnumC0109e.GLOBAL) {
    m299c(builderAddRoute);
} else {
    m298b(builderAddRoute);
}
ParcelFileDescriptor parcelFileDescriptorEstablish = builderAddRoute.establish();
this.f600c = parcelFileDescriptorEstablish; // Stored, never read or written!
```

1. **In `global` mode (enabled in `vault-config.json`), [`UploadModel.m299c`](../evidence/stage1/decompiled/net/cobalt/note/app/UploadModel.java#L96-L129):**
   Calls `addDisallowedApplication()` (bypassing the dead TUN) **ONLY** on:
   - Active system `WebView` provider (`WebView.getCurrentWebViewPackage()`) + **6 WebView/Chrome packages** (`AbstractC0365a.f783c`: `com.google.android.webview`, `com.android.webview`, `com.android.chrome`, `com.chrome.beta`, `com.chrome.dev`, `com.chrome.canary`),
   - **14 messaging apps** (`AbstractC0365a.f782b`: Telegram, Telegram Web, WeChat, QQ, WeCom, WhatsApp, WhatsApp Business, Signal, Messenger, LINE, Viber, Discord, Skype, Snapchat — preserving chat/victim trust while denying background telemetry),
   - Stage 1 itself (`net.cobalt.note.app`) and Stage 2 (`childPackageName`: `ayc.npxpndk.oyjnxuesz`).
   **Every other app on the device** (including Google Play Protect, GMS, Play Store, banking apps, and AVs) is routed into `10.99.0.1/32` with no reader/writer on `f600c`, completely blackholing their network checks during sideloading!
2. **In `blacklist` mode (code present, inactive here), [`UploadModel.m298b`](../evidence/stage1/decompiled/net/cobalt/note/app/UploadModel.java#L69-L93):**
   Calls `addDisallowedApplication()` on every installed app *except* the 30 Google/OEM/AV packages in [`AbstractC0365a.f781a`](../evidence/stage1/decompiled/p033s/AbstractC0365a.java#L11) (`gms`, `gsf`, `vending`, `odad`, MIUI/Huawei/Honor/Samsung/Motorola/ColorOS/OnePlus/Oplus/Vivo/Asus/Lenovo/Sony/LG security centers, Avast, AVG, Bitdefender, ESET, Norton, Symantec, TrendMicro, Webroot/McAfee/AT&T).
3. **Automatic Teardown ([`C0245e.m254a`](../evidence/stage1/decompiled/p023n/C0245e.java#L167) → [`C0125c.m127e`](../evidence/stage1/decompiled/p014h/C0125c.java#L58-L81)):**
   Immediately once Stage 2 installation succeeds, Stage 1 closes `f600c`, stops `UploadModel` (`stopForeground(true); stopSelf()`), and clears `shell_vpn_protected_package` preferences so normal connectivity resumes before launching Stage 2.

### 4.5 Install Coordinator State Machine & OEM Bypass (`C0015e`, `C0024n`, `C0019i`, `RunnableC0017g`, `C0254n`)

1. **VPN Gate (`onActivityResult` `7201`):** Checks `VpnService.prepare(context)` and prompts victim (`RESULT_OK = -1`) before starting `UploadModel`.
2. **Install Permission Gate (`7202` -> internal `6101`):** Checks `PackageManager.canRequestPackageInstalls()`. On Android 8+, opens translucent `WidgetFragment`, which launches `Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES` (request `6101`) and polls until granted.
3. **OEM Branching ([`C0248h.m268a`](../evidence/stage1/decompiled/p023n/C0248h.java#L18-L50) & [`RunnableC0017g`](../evidence/stage1/decompiled/p002b/RunnableC0017g.java#L57-L66)):**
   - **Xiaomi / Redmi / POCO / MIUI devices (`req 7204`):** Bypasses `PackageInstaller.Session` and invokes [`C0049i.m93b`](../evidence/stage1/decompiled/p004c/C0049i.java#L102-L168), building a standard `Intent(ACTION_VIEW)` for `content://net.cobalt.note.app.shell.fileprovider/shell-runtime/.../sad2s.apk` (`application/vnd.android.package-archive`, handled by `NotificationClient`) so MIUI's package installer proceeds without session restrictions.
   - **Standard Android Devices (`req 7203` via [`C0254n.m273a`](../evidence/stage1/decompiled/p023n/C0254n.java#L71-L99) + [`LaunchFix`](../evidence/stage1/decompiled/p004c/LaunchFix.java)):** Opens a `PackageInstaller.Session` (`MODE_FULL_INSTALL`), sets **`setOriginatingUri("https://play.google.com/store")`** and **`setReferrerUri("https://play.google.com")`** (`spoofStore: true`), invokes reflection via `LaunchFix.tuneSessionParams()` (`setInstallReason(4)`, `setRequireUserAction(2)` on API 31+ to minimize confirmation prompts), streams `sad2s.apk` as `"base.apk"`, and commits to [`BaseSupport`](../evidence/stage1/decompiled/net/cobalt/note/app/BaseSupport.java).
4. **Completion Confirmation:** Driven either by `BaseSupport` (`STATUS_PENDING_USER_ACTION = -1` -> `LaunchFix.startConfirm()`, `STATUS_SUCCESS = 0`) or by [`MainHandler`](../evidence/stage1/decompiled/net/cobalt/note/app/MainHandler.java) (`PACKAGE_ADDED` / `PACKAGE_REPLACED`), which finalizes `shell_install_operation` prefs, tears down `UploadModel`, and launches `SplashActivity` 500 ms later (`C0245e.m254a`).

---

## 5. Stage 2 Analysis (`sad2s.apk` — DPT-Packed Payload)

### 5.1 DPT Native Shell (`luoyesiqiu/dpt-shell`) & Unpacking Boundary

Decrypted `sad2s.apk` carries a tiny `classes.dex` (`129,013` bytes, **6 classes** total under `ayc.npxpndk.oyjnxuesz.shell.*`, incl. generated stubs `a`/`b`; no `R` class in `class_defs`):

- [`ProxyComponentFactory`](../evidence/stage2/dpt_stub/ProxyComponentFactory.java) (`AppComponentFactory`) and [`ProxyApplication`](../evidence/stage2/dpt_stub/ProxyApplication.java) execute before any app component is instantiated.
- [`AbstractC0000a.m7c()`](../evidence/stage2/dpt_stub/AbstractC0000a.java#L59-L188) checks `VMRuntime.vmInstructionSet()`, compares CRC32, extracts `assets/vwwwwwvwww/<isa>/lib830f622c2304076e.so` (`arm`, `arm64`, `x86`, `x86_64`) into `<dataDir>/dpt-libs/<isa>/lib830f622c2304076e.so`, sets mode `0444` (`Os.chmod(..., 292)`), and loads it via `JniBridge.m0a()` (`System.load()`).
- [`JniBridge`](../evidence/stage2/dpt_stub/JniBridge.java) invokes native methods (`m1ia()`, `cbde(ClassLoader)`, `rapn()`, `rcf()`, `m2ra(String)`, `craoc(String)`, `rde(ClassLoader, String)`, `gap()`, `gdp()`, `clinit()`). Native strings confirm `luoyesiqiu/dpt-shell` (NDK `clang 18.0.1` r27, `bytehook` PLT hooks monitoring `android_dlopen_ext`, `DexPathList`, anti-Frida/anti-debug checks) unsealing high-entropy payloads measured by [`../scripts/hunt_packed_dex.py`](../scripts/hunt_packed_dex.py):
  - `assets/meta/shard.cfg`: `7,451,735` bytes, entropy **`8.000`**
  - `assets/files/strings_v5.cfg`: `62,485` bytes, entropy **`7.997`**
  - `assets/meta/values.dat`: `35,000` bytes, entropy **`7.994`**
  - `assets/meta/manifest.cfg`: `18,879` bytes, entropy **`7.991`**
  - `assets/d_shell_data_001`: `224` bytes (`7.046`), `assets/OoooooOooo`: `16` bytes (`1.186`).

> [!NOTE]
> **Decompilation & Class-Count Clarification:** Earlier automated triage logs noted `progress: 0 of 1196` in JADX; that number counts **all ZIP/resource entries** in `sad2s.apk` (`1,194` non-dir entries), *not* decrypted classes. Because `shard.cfg` remains encrypted statically and `nitanmarcel/dpt-unpacker` failed (`decrypted shell config isn't UTF-8`), exact runtime Java method bodies inside the packed payload require dynamic memory dumping in an isolated offline sandbox.

### 5.2 Complete End-to-End Phishing UI Flow (Verified from 17 Layout XMLs)

All **17 custom layouts** preserved in [`../evidence/stage2/layouts/`](../evidence/stage2/layouts/) plus [`strings.xml`](../evidence/stage2/strings.xml) expose a sophisticated multi-step Indian MoRTH / NIC **mParivahan** credential-harvesting funnel built around a **₹1 "refundable verification fee"**:

```mermaid
flowchart LR
    L1["1. SplashActivity\n(activity_splash.xml)\nNo LAUNCHER category"] --> L2["2. SignInActivity\n(activity_signin.xml)\n+91 Phone & Vehicle Reg"]
    L2 --> L3["3. Verification Prompt\n(dialog_payment_prompt.xml)\nPay INR 1 Refundable"]
    L3 --> L4["4. PaymentMethodActivity\n(activity_payment_method.xml)\nDynamic Coercion Banners"]
    L4 -->|Card Selected| L5["5a. CardPaymentActivity\nCard No, Name, Expiry, CVV"]
    L5 --> L6["5b. CardFailedActivity\n'Invalid Card Details' Loop\n/ dialog_payment_failed"]
    L4 -->|UPI Selected| L7["6a. UpIPinActivity\nCustom Keypad -> ENTER UPI PIN"]
    L7 --> L8["6b. VerifyingUpiPinActivity\n/ WrongUpiPinActivity\n'Incorrect UPI PIN' Loop"]
    L6 -.->|Try Again / Switch Method| L4
    L8 -.->|Retry Payment| L7
    L4 -->|After Harvest / Exit| L9["7. SuccessAnimationActivity\n& PaymentReceiptActivity\nFake UTR Receipt"]
    L9 --> L10["8. ChallanDetailActivity /\nbottomsheet_server_down\n5s Website Redirect"]
    L10 --> L11["9. ChallanWebActivity\n(mParivahan · echallan WebView)"]
```

Key UI stages and manipulation mechanisms:
1. **Fake Gov Impersonation ([`activity_splash.xml`](../evidence/stage2/layouts/activity_splash.xml), [`activity_signin.xml`](../evidence/stage2/layouts/activity_signin.xml)):** Indian tricolor header bar (`#ff9933` / `#ffffff` / `#138808`), `"Ministry of Road Transport & Highways · MoRTH"`, `"Secured by NIC · Digital India"`, pre-checked `cb_terms`, decorative `"QUICK SERVICES"` tiles (`RC Status`, `DL Services`, `Pay Tax`, `RTO Locator`), fake metrics (`"2.4Cr+"`, `"31Cr+"`), harvesting **10-digit mobile number (`et_mobile`)** and **vehicle registration (`et_vehicle`)**.
2. **₹1 Verification Pretext ([`dialog_payment_prompt.xml`](../evidence/stage2/layouts/dialog_payment_prompt.xml)):** Bottom sheet promising to fetch pending e-Challans via a *"One-time refundable verification fee"* of **`₹1`** (*"100% refundable within 24 hours"*).
3. **Coercion Switching Banners ([`activity_payment_method.xml`](../evidence/stage2/layouts/activity_payment_method.xml)):** Lists fake BHIM (`"Certified"`), `UPI ID / V...` (`RECOMMENDED`), `Google Pay` (`INSTANT`), `PhonePe` (`POPULAR`), `Paytm`, `Credit Card` (`RECOMMENDED`), and `Debit Card`. Crucially contains two hidden (`visibility="gone"`) alert banners toggled dynamically to pivot victims between payment tracks after capture:
   - `upi_warning_banner`: `"UPI Server Temporarily Unavailable — NPCI UPI servers are experiencing high load. Please use Debit/Credit Card to complete your payment."`
   - `card_warning_banner`: `"Card Payment Gateway Down — Bank card servers are down. UPI is now available — please complete payment via UPI."`
4. **Card Harvesting Track ([`activity_card_payment.xml`](../evidence/stage2/layouts/activity_card_payment.xml), [`activity_card_failed.xml`](../evidence/stage2/layouts/activity_card_failed.xml), [`dialog_payment_failed.xml`](../evidence/stage2/layouts/dialog_payment_failed.xml)):** Interactive card preview updating live; inputs **`et_number`**, **`et_name`**, **`et_expiry`**, **`et_cvv`**, and `"Securely save this card..."` checkbox. Submitting triggers `"Processing Card Payment..."` -> **`"Payment Failed — Reason: Invalid Card Details"`** + `"Try Again"` / `"Switch Method"` to induce multiple cards or switch to UPI.
5. **UPI PIN Harvesting Track ([`activity_upi_pin.xml`](../evidence/stage2/layouts/activity_upi_pin.xml), [`activity_verifying_upi_pin.xml`](../evidence/stage2/layouts/activity_verifying_upi_pin.xml), [`activity_wrong_upi_pin.xml`](../evidence/stage2/layouts/activity_wrong_upi_pin.xml)):** Custom numeric keypad (`btn_key_0..9`, `btn_delete`, `btn_confirm`), ironical NPCI boilerplate (*"Never enter your UPI PIN to receive money"*), fake verification spinner -> **`"Reason: Incorrect UPI PIN entered"`** + `"Retry Payment"` so victims re-type their genuine PIN(s) repeatedly.
6. **Stall & Redirect Exit ([`activity_success_animation.xml`](../evidence/stage2/layouts/activity_success_animation.xml), [`activity_payment_receipt.xml`](../evidence/stage2/layouts/activity_payment_receipt.xml), [`activity_challan_details.xml`](../evidence/stage2/layouts/activity_challan_details.xml), [`bottomsheet_server_down.xml`](../evidence/stage2/layouts/bottomsheet_server_down.xml), [`activity_challan_web.xml`](../evidence/stage2/layouts/activity_challan_web.xml)):** Fake Lottie checkmark + `"Payment Successful"` receipt with spoofed UTR (`tv_utr`), followed by **`"App Server Temporarily Down"`** and a 5-second countdown (`tv_countdown`) redirecting into `ChallanWebActivity`.

### 5.3 Persistence, Local Data Stores, C2 & Unresolved Native Libraries

- **SMS Exfiltration Outbox Artifacts:** [`backup_rules.xml`](../evidence/stage2/res_xml/backup_rules.xml) and [`data_extraction_rules.xml`](../evidence/stage2/res_xml/data_extraction_rules.xml) explicitly exclude Android Auto Backup / device transfers on SQLite database **`sms_v2_outbox.db`** (`-wal`, `-shm`) and **`sms_history_cursor_v2.xml`**, proving structured Room/SQLite queuing and cursor-based incremental SMS sync.
- **Account Sync & Reboot Resilience:** [`authenticator.xml`](../evidence/stage2/res_xml/authenticator.xml) and [`sync_adapter.xml`](../evidence/stage2/res_xml/sync_adapter.xml) register hidden (`userVisible="false"`, `isAlwaysSyncable="true"`) sync adapter infrastructure (`accountType="com.veltrix.documents"`, `contentAuthority="com.veltrix.documents.sync"`), alongside `BootReceiver` (`directBootAware="true"`) and `SyncForegroundService` (`remoteMessaging`, `stopWithTask="false"`).
- **Bundled Firebase & Google Libraries:** `kotlin-tooling-metadata.json` + property descriptors in `sad2s.apk` confirm bundled Firebase Firestore, Firebase Messaging (`play-services-cloud-messaging 17.2.0`; no `firebase-messaging.properties` in the APK), Firebase Installations, Room, WorkManager, OkHttp3, and Protobuf runtime targeting project **`ghostx-panel`** (`https://ghostx-panel-default-rtdb[.]firebaseio[.]com`, sender `407145950785`, storage `ghostx-panel[.]firebasestorage[.]app`).
- **Native SOCKS5 Library (`lib/arm64-v8a/libhev-socks5-server.so`):** `183,192`-byte ELF64 AArch64 shared library (`Android NDK r29`, GNU BuildID `a9edf78813909c417ef23ff4beefb37bb425b484`) matching open-source `heiher/hev-socks5-server`. Exports `JNI_OnLoad`, `hev_socks5_server_main_from_file`, `hev_socks5_server_main_from_str`, `hev_socks5_server_quit`, and `hev_config_get_{listen,bind,auth}_*` getters. No YAML config (`main.yml`) or hardcoded remote IP exists in unpacked assets or `.rodata`; any caller parameters remain inside `assets/meta/shard.cfg`.

---

## 6. Reproducing Static Analysis & Next Dynamic Steps

The sample is tracked at `samples/Mparivahan_NextGen.apk` (verify SHA-256 `b26d3de8...` against [`../evidence/hashes/sha256.txt`](../evidence/hashes/sha256.txt)). Install deps with `pip install -r requirements.txt`, then run from repo root:

```bash
# 1. Strip injected AXML junk chunks and decode Stage 1 AndroidManifest.xml
python3 scripts/reconstruct_manifest.py

# 2. Extract manifest key & peel CRLX v1 -> SVLT v2 layers to recover Stage 2
python3 scripts/decrypt_payload.py

# 3. Inventory Stage 1 DEX classes, strings, and regex IOCs
python3 scripts/dex_inventory.py

# 4. Inspect Stage 2 DPT encrypted assets & scan for plain/XOR DEX headers
python3 scripts/hunt_packed_dex.py
```

**Highest-value dynamic step (air-gapped / no-network Android VM only):** Attach Frida to `ayc.npxpndk.oyjnxuesz`, hook `JniBridge.cbde` / `BaseDexClassLoader` / `DexPathList.makeDexElements`, and dump the unsealed Stage 2 DEX from memory to resolve exact Firestore collections, HTTP `baseUrl`, `sms_v2_outbox.db` upload routes, and `libhev-socks5-server.so` caller arguments.

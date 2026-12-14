# Security & Safe-Handling Policy

## Purpose & Scope

This repository documents static reverse engineering and passive infrastructure analysis of an Android banking/credential-theft malware campaign impersonating India's **mParivahan / NextGen mParivahan** RTO e-Challan portal ([`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk) -> `sad2s.apk`).

All content is published **strictly for threat intelligence, defensive research, detection engineering, and educational purposes**. Passive infrastructure assessment dated 2026-12-06, rechecked 2026-12-14 ([`docs/INFRASTRUCTURE.md`](docs/INFRASTRUCTURE.md) §7).

[`LICENSE`](LICENSE) covers the original documentation and scripts in this repository only; it does not cover `samples/Mparivahan_NextGen.apk` or verbatim attacker assets under `evidence/`.

## Artifact Retention Policy

- **Preserved Stage-1 Sample:** [`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk) (full hash: [`evidence/hashes/sha256.txt`](evidence/hashes/sha256.txt)) is retained in `samples/` solely for static verification and defensive research so all [`scripts/`](scripts/) work reproducibly after cloning.
- **Excluded Unpacked & Secondary Binaries:** Unpacked Stage 2 (`sad2s.apk`), decrypted payload containers, raw DEX bytecode, encrypted DPT `.cfg`/`.dat` blobs, and native `.so` libraries generated inside `work/` remain ignored via [`.gitignore`](.gitignore).
- **Defanged Network Indicators:** Malicious URLs and hosts in [`iocs/iocs.txt`](iocs/iocs.txt) and documentation are **defanged** (`hxxps://`, `[.]`). Benign tooling/provider endpoints (reproduction commands) and code literals in raw evidence may appear live.

## Safe Handling Guidelines

> [!CAUTION]
> [`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk) is a **live malicious Android dropper**. Never install or execute it on any physical Android device or networked emulator.

When working with the sample or running [`scripts/`](scripts/):

1. Work inside an isolated, air-gapped or non-routed analysis VM / container.
2. Perform **static / Python extraction only**; do not install Stage 1 or unpack/execute Stage 2 (`sad2s.apk`) with internet or cellular connectivity enabled.
3. Do not probe live C2, Tailscale Funnel, shortener, or Firebase endpoints.
4. Never open `evidence/stage1/vault/` HTML/JS in a browser — it is verbatim attacker code (`upgrade-template/index.html` loads sibling JS) and executes offline. Read it as text only.
5. Expect host antivirus/EDR to quarantine or delete the sample on clone; plan analysis copies accordingly and verify the SHA-256 after any copy.
6. Password-protect the sample before transferring it anywhere outside the analysis VM.

## Reporting Active Infrastructure

If you are an infrastructure provider, registrar, or CERT/CSIRT investigating this campaign, refer to [`docs/INFRASTRUCTURE.md`](docs/INFRASTRUCTURE.md) and [`iocs/iocs.txt`](iocs/iocs.txt) for documented hosts, certificates, and abuse points of contact.

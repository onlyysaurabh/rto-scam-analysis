# Security & Safe-Handling Policy

## Purpose & Scope

This repository documents static reverse engineering and passive infrastructure analysis of an Android banking/credential-theft malware campaign impersonating India's **mParivahan / NextGen mParivahan** RTO e-Challan portal ([`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk) -> `sad2s.apk`).

All content is published **strictly for threat intelligence, defensive research, detection engineering, and educational purposes**.

## Artifact Retention Policy

- **Preserved Stage-1 Sample:** [`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk) (`SHA-256: b26d3de8...`) is retained in `samples/` solely for static verification and defensive research so all [`scripts/`](scripts/) work reproducibly after cloning.
- **Excluded Unpacked & Secondary Binaries:** Unpacked Stage 2 (`sad2s.apk`), decrypted payload containers, raw DEX bytecode, encrypted DPT `.cfg`/`.dat` blobs, and native `.so` libraries generated inside `work/` remain ignored via [`.gitignore`](.gitignore).
- **Defanged Network Indicators:** All URLs, domains, and infrastructure indicators in [`iocs/iocs.txt`](iocs/iocs.txt) and documentation are **defanged** (`hxxps://`, `[.]`).

## Safe Handling Guidelines

> [!CAUTION]
> [`samples/Mparivahan_NextGen.apk`](samples/Mparivahan_NextGen.apk) is a **live malicious Android dropper**. Never install or execute it on any physical Android device or networked emulator.

When working with the sample or running [`scripts/`](scripts/):

1. Work inside an isolated, air-gapped or non-routed analysis VM / container.
2. Perform **static / Python extraction only**; do not install Stage 1 or unpack/execute Stage 2 (`sad2s.apk`) with internet or cellular connectivity enabled.
3. Do not probe live C2, Tailscale Funnel, shortener, or Firebase endpoints.

## Reporting Active Infrastructure

If you are an infrastructure provider, registrar, or CERT/CSIRT investigating this campaign, refer to [`docs/INFRASTRUCTURE.md`](docs/INFRASTRUCTURE.md) and [`iocs/iocs.txt`](iocs/iocs.txt) for documented hosts, certificates, and abuse points of contact.

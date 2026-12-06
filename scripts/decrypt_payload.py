#!/usr/bin/env python3
"""Decrypt Stage 1's CRLX/SVLT payload asset from the APK manifest key.

Implements the exact two-layer XOR stream observed in p031r.C0294a / p031r.C0295b:
  1. Read `vault_payload_key` (Base64) and `vault_payload_asset` from binary manifest.
  2. Layer 1 (CRLX v1): keyA = SHA-256(key + b"|crlx-v1"), keyB = IV1.
  3. Layer 2 (SVLT v2): keyA = key, keyB = IV2.
  4. Write decrypted ZIP container and extract its contents cleanly.
"""

from __future__ import annotations

import argparse
import base64
import hashlib
import io
import zipfile
from pathlib import Path


def _read_manifest_utf16_value(manifest: bytes, key_name: str) -> str:
    """Locate a key name in binary XML UTF-16LE string pool and return the next string."""
    needle = key_name.encode("utf-16le")
    idx = manifest.find(needle)
    if idx < 0:
        raise ValueError(f"Manifest meta-data string {key_name!r} not found")
    # UTF-16LE string pool layout stores 2-byte char length prefix before the string data.
    # For vault meta-data pairs, the value string follows immediately after key + NUL.
    pos = idx + len(needle) + 2
    if pos + 2 > len(manifest):
        raise ValueError(f"Unexpected end of manifest reading {key_name!r}")
    char_len = int.from_bytes(manifest[pos - 2 : pos], "little")
    # Check if the null terminator sits at pos-2 and length prefix starts right after.
    if char_len == 0:
        char_len = int.from_bytes(manifest[pos : pos + 2], "little")
        pos += 2
    value_bytes = manifest[pos : pos + char_len * 2]
    return value_bytes.decode("utf-16le")


def xor_stream(buf: bytes, key_a: bytes, key_b: bytes) -> bytes:
    """Two-key repeating XOR stream matching p031r.C0294a."""
    la, lb = len(key_a), len(key_b)
    return bytes(c ^ key_a[i % la] ^ key_b[i % lb] for i, c in enumerate(buf))


def decrypt_vault(blob: bytes, vault_key: bytes) -> bytes:
    """Peel CRLX v1 and SVLT v2 layers to recover the plaintext ZIP payload."""
    data = blob
    if data[:4] == b"CRLX":
        ver = data[4]
        if ver != 1:
            raise ValueError(f"Unsupported CRLX version: {ver}")
        iv_len = data[5]
        iv1 = data[6 : 6 + iv_len]
        key_a1 = hashlib.sha256(vault_key + b"|crlx-v1").digest()
        data = xor_stream(data[6 + iv_len :], key_a1, iv1)

    if data[:4] != b"SVLT":
        raise ValueError(f"Expected SVLT header after outer layer, got {data[:4]!r}")
    ver2 = data[4]
    if ver2 != 2:
        raise ValueError(f"Unsupported SVLT version: {ver2}")
    iv2_len = data[5]
    iv2 = data[6 : 6 + iv2_len]
    return xor_stream(data[6 + iv2_len :], vault_key, iv2)


def main() -> None:
    parser = argparse.ArgumentParser(description="Decrypt CRLX/SVLT payload asset from Stage 1 APK")
    parser.add_argument(
        "--apk",
        default="samples/Mparivahan_NextGen.apk",
        help="Path to Stage 1 APK (default: samples/Mparivahan_NextGen.apk)",
    )
    parser.add_argument(
        "--out-dir",
        default="work/payload_unzip",
        help="Directory to extract decrypted ZIP contents (default: work/payload_unzip)",
    )
    parser.add_argument(
        "--out-bin",
        default="work/payload_decrypted.bin",
        help="Path to save decrypted ZIP container (default: work/payload_decrypted.bin)",
    )
    args = parser.parse_args()

    with zipfile.ZipFile(args.apk) as zf:
        manifest = zf.read("AndroidManifest.xml")
        key_b64 = _read_manifest_utf16_value(manifest, "vault_payload_key")
        vault_key = base64.b64decode(key_b64)
        try:
            asset_name = _read_manifest_utf16_value(manifest, "vault_payload_asset")
        except ValueError:
            asset_name = "payload.bin"
        asset_path = f"assets/{asset_name}"
        blob = zf.read(asset_path)

    print(f"vault_payload_key (b64): {key_b64}")
    print(f"Decoded key ({len(vault_key)} B):   {vault_key.hex()}")
    print(f"Encrypted blob ({asset_path}): {len(blob):,} bytes, magic={blob[:4]!r}")

    plain_zip = decrypt_vault(blob, vault_key)
    out_bin = Path(args.out_bin)
    out_bin.parent.mkdir(parents=True, exist_ok=True)
    out_bin.write_bytes(plain_zip)

    out_dir = Path(args.out_dir)
    out_dir.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(io.BytesIO(plain_zip)) as pzip:
        print("Decrypted ZIP contents:")
        for info in pzip.infolist():
            print(f"  {info.file_size:>10}  {info.filename}")
        pzip.extractall(out_dir)

    child_apk = out_dir / "payload" / "sad2s.apk"
    if child_apk.is_file():
        digest = hashlib.sha256(child_apk.read_bytes()).hexdigest()
        print(f"Child APK SHA-256 ({child_apk}): {digest}")


if __name__ == "__main__":
    main()

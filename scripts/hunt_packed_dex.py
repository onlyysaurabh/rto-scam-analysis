#!/usr/bin/env python3
"""Scan Stage 2 DPT-packed assets for entropy, single-byte XOR DEX headers, and zlib streams."""

from __future__ import annotations

import argparse
import collections
import math
import zipfile
import zlib

TARGET_ASSETS = [
    "assets/meta/shard.cfg",
    "assets/meta/manifest.cfg",
    "assets/meta/values.dat",
    "assets/files/strings_v5.cfg",
    "assets/d_shell_data_001",
    "assets/OoooooOooo",
]
ZLIB_HEADERS = [b"\x78\x9c", b"\x78\x01", b"\x78\xda", b"\x78\x5e"]


def shannon_entropy(data: bytes) -> float:
    """Compute Shannon entropy in bits/byte."""
    if not data:
        return 0.0
    counts = collections.Counter(data)
    total = len(data)
    return -sum((c / total) * math.log2(c / total) for c in counts.values())


def main() -> None:
    parser = argparse.ArgumentParser(description="Inspect Stage 2 APK DPT packer assets")
    parser.add_argument(
        "--apk",
        default="work/payload_unzip/payload/sad2s.apk",
        help="Path to decrypted Stage 2 APK (default: work/payload_unzip/payload/sad2s.apk)",
    )
    args = parser.parse_args()

    with zipfile.ZipFile(args.apk) as zf:
        entries = [i.filename for i in zf.infolist() if not i.is_dir()]
        print(f"ZIP entries scanned: {len(entries)}")

        print("\n=== DPT Asset Entropy ===")
        for rel in TARGET_ASSETS:
            if rel in entries:
                data = zf.read(rel)
                print(f"{rel:32s} size={len(data):>9,} entropy={shannon_entropy(data):.3f}")

        print("\n=== Plain / Single-Byte XOR DEX Header Scan ===")
        dex_magic = b"dex\n03"
        for name in entries:
            data = zf.read(name)
            for key in range(256):
                needle = bytes(b ^ key for b in dex_magic) if key else dex_magic
                idx = data.find(needle)
                if idx >= 0:
                    ver = bytes(b ^ key for b in data[idx : idx + 7]).decode("latin1", "replace")
                    print(f"DEX magic {ver!r} hit xor={key:#04x} at {idx} in {name} ({len(data):,} B)")
                    break

        print("\n=== Zlib Header Probe ===")
        for rel in TARGET_ASSETS[:4]:
            if rel not in entries:
                continue
            data = zf.read(rel)
            hits: list[tuple[int, str]] = []
            for hdr in ZLIB_HEADERS:
                pos = 0
                while len(hits) <= 200:
                    idx = data.find(hdr, pos)
                    if idx < 0:
                        break
                    hits.append((idx, hdr.hex()))
                    pos = idx + 1
            print(f"{rel}: candidate headers={len(hits)} sample={hits[:5]}")
            for idx, _ in hits[:3]:
                try:
                    out = zlib.decompress(data[idx:])
                    print(f"  zlib at {idx} -> {len(out)} B head={out[:16].hex()}")
                except zlib.error:
                    pass


if __name__ == "__main__":
    main()

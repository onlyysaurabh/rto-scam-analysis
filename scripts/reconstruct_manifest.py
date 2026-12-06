#!/usr/bin/env python3
"""Reconstruct Stage 1's intentionally malformed binary AndroidManifest.xml.

The Stage 1 dropper (Mparivahan_NextGen.apk) pads AndroidManifest.xml to ~56.8 MB
with non-standard AXML chunks (0xd334, 0x874e, 0x7fbc, 0x1111, 0x017e, 0x017f),
a decoy/corrupted leading STRING_POOL chunk, and a trailing fake PK/zero block
to crash aapt, apksigner, and apktool.

This script filters the AXML chunk stream to retain only the valid STRING_POOL
chunk (the second/last valid 0x0001 chunk), the RESOURCE_MAP (0x0180), and
standard XML tree chunks (0x0100-0x0104), rebuilds a spec-compliant AXML header,
and decodes it to clean XML via androguard.
"""

from __future__ import annotations

import argparse
import os
import struct
import xml.etree.ElementTree as ET
import zipfile
from pathlib import Path

from androguard.core.axml import AXMLPrinter
from loguru import logger

logger.disable("androguard")

ANDROID_NS = "http://schemas.android.com/apk/res/android"
STANDARD_XML_CHUNKS = {0x0100, 0x0101, 0x0102, 0x0103, 0x0104}


def _is_valid_string_pool(chunk: bytes) -> bool:
    """Return True if a 0x0001 chunk has coherent string-pool bounds."""
    if len(chunk) < 28:
        return False
    _ctype, hdr_size, total_size, str_count, style_count, _flags, str_start, _style_start = (
        struct.unpack_from("<HHIIIIII", chunk, 0)
    )
    if hdr_size < 28 or total_size != len(chunk) or str_count == 0:
        return False
    offsets_end = hdr_size + 4 * (str_count + style_count)
    return offsets_end <= str_start <= len(chunk)


def rebuild_axml(raw: bytes) -> tuple[bytes, list[tuple[int, int, int]]]:
    """Strip junk/decoy chunks and return (rebuilt_axml_bytes, chunk_log)."""
    if len(raw) < 8:
        raise ValueError(f"Manifest too short ({len(raw)} bytes)")

    chunks_seen: list[tuple[int, int, int]] = []
    string_pools: list[bytes] = []
    resource_maps: list[bytes] = []
    xml_nodes: list[bytes] = []

    pos = 8
    while pos + 8 <= len(raw):
        ctype, _hdr_size, size = struct.unpack_from("<HHI", raw, pos)
        if size < 8 or pos + size > len(raw):
            break
        chunks_seen.append((pos, ctype, size))
        chunk = raw[pos : pos + size]
        if ctype == 0x0001:
            string_pools.append(chunk)
        elif ctype == 0x0180:
            resource_maps.append(chunk)
        elif ctype in STANDARD_XML_CHUNKS:
            xml_nodes.append(chunk)
        pos += size

    valid_pools = [p for p in string_pools if _is_valid_string_pool(p)]
    if not valid_pools:
        raise ValueError("No valid STRING_POOL (0x0001) chunk found")

    # Stage 1 places a decoy/corrupt pool first and the authentic pool second.
    chosen_pool = valid_pools[-1]
    body = chosen_pool + b"".join(resource_maps) + b"".join(xml_nodes)
    rebuilt = struct.pack("<HHI", 0x0003, 0x0008, 8 + len(body)) + body
    return rebuilt, chunks_seen


def decode_and_summarize(rebuilt: bytes) -> tuple[str, dict[str, int]]:
    """Decode rebuilt AXML via AXMLPrinter and compute manifest component counts."""
    xml_raw = AXMLPrinter(rebuilt).get_xml()
    xml_text = xml_raw.decode("utf-8", errors="replace") if isinstance(xml_raw, bytes) else xml_raw

    root = ET.fromstring(xml_text)
    perms = root.findall("uses-permission")
    app = root.find("application")
    real_components = 0
    decoy_components = 0
    meta_count = 0
    if app is not None:
        for child in app:
            name = child.attrib.get(f"{{{ANDROID_NS}}}name", "")
            if child.tag == "meta-data":
                meta_count += 1
            elif ".internal.C_" in name:
                decoy_components += 1
            elif child.tag in {"activity", "service", "receiver", "provider"}:
                real_components += 1

    stats = {
        "lines": len(xml_text.splitlines()),
        "uses_permissions": len(perms),
        "decoy_components": decoy_components,
        "real_components": real_components,
        "meta_data": meta_count,
    }
    return xml_text, stats


def main() -> None:
    parser = argparse.ArgumentParser(description="Reconstruct Stage 1 AndroidManifest.xml")
    parser.add_argument(
        "--apk",
        default="samples/Mparivahan_NextGen.apk",
        help="Path to Stage 1 APK (default: samples/Mparivahan_NextGen.apk)",
    )
    parser.add_argument(
        "--out-xml",
        default="work/stage1_AndroidManifest.xml",
        help="Path to write reconstructed XML (default: work/stage1_AndroidManifest.xml)",
    )
    parser.add_argument(
        "--out-bin",
        default="work/stage1_AndroidManifest.rebuilt.bin",
        help="Path to write stripped binary AXML (default: work/stage1_AndroidManifest.rebuilt.bin)",
    )
    args = parser.parse_args()

    with zipfile.ZipFile(args.apk) as zf:
        raw = zf.read("AndroidManifest.xml")

    rebuilt, chunks_seen = rebuild_axml(raw)
    xml_text, stats = decode_and_summarize(rebuilt)

    out_xml = Path(args.out_xml)
    out_xml.parent.mkdir(parents=True, exist_ok=True)
    out_xml.write_text(xml_text, encoding="utf-8")

    out_bin = Path(args.out_bin)
    out_bin.parent.mkdir(parents=True, exist_ok=True)
    out_bin.write_bytes(rebuilt)

    print(f"Original AndroidManifest.xml: {len(raw):,} bytes ({len(chunks_seen)} AXML chunks)")
    print(f"Rebuilt clean binary AXML:    {len(rebuilt):,} bytes -> {os.fspath(out_bin)}")
    print(f"Decoded XML:                  {len(xml_text):,} bytes -> {os.fspath(out_xml)}")
    print(
        "Parsed summary: "
        f"lines={stats['lines']}, uses-permission={stats['uses_permissions']}, "
        f"real_components={stats['real_components']}, "
        f"decoy_components={stats['decoy_components']}, meta-data={stats['meta_data']}"
    )


if __name__ == "__main__":
    main()

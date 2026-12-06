#!/usr/bin/env python3
"""Inventory DEX classes, methods, strings, and regex IOC hits inside an APK."""

from __future__ import annotations

import argparse
import re
import zipfile
from pathlib import Path

from androguard.core.dex import DEX
from loguru import logger

logger.disable("androguard")

IOC_PATTERNS = {
    "URL": re.compile(r'https?://[^\s"\'<>\\]+', re.I),
    "DOMAIN": re.compile(r"\b(?:[a-z0-9-]+\.)+[a-z]{2,}\b", re.I),
    "IP": re.compile(r"\b\d{1,3}\.\d{1,3}\.\d{1,3}\.\d{1,3}\b"),
    "EMAIL": re.compile(r"\b[\w.+-]+@[\w-]+\.[\w.-]+\b"),
    "PHONE_INR": re.compile(r"(?:\+?91[-\s]?)?[6-9]\d{9}"),
}


def main() -> None:
    parser = argparse.ArgumentParser(description="Enumerate DEX classes, strings, and IOCs in an APK")
    parser.add_argument(
        "--apk",
        default="samples/Mparivahan_NextGen.apk",
        help="Path to APK file (default: samples/Mparivahan_NextGen.apk)",
    )
    parser.add_argument(
        "--out-dir",
        default="work",
        help="Output directory for inventory reports (default: work)",
    )
    args = parser.parse_args()

    out_dir = Path(args.out_dir)
    out_dir.mkdir(parents=True, exist_ok=True)

    all_strings: set[str] = set()
    class_lines: list[str] = []
    string_lines: list[str] = []

    with zipfile.ZipFile(args.apk) as zf:
        dex_names = sorted(n for n in zf.namelist() if re.fullmatch(r"classes\d*\.dex", n))
        for dex_name in dex_names:
            dex = DEX(zf.read(dex_name))
            classes = dex.get_classes()
            methods = dex.get_methods()
            strs = sorted(set(dex.get_strings()))

            class_lines.append(f"\n########## {dex_name} ##########")
            class_lines.append(
                f"classes={len(classes)}  methods={len(methods)}  strings={len(strs)}"
            )
            class_lines.append("---- CLASSES ----")
            class_lines.extend(f"  {c.get_name()}" for c in classes)

            string_lines.append(f"\n########## {dex_name} ({len(strs)} strings) ##########")
            string_lines.extend(repr(s) for s in strs)
            all_strings.update(strs)

    (out_dir / "dex_classes.txt").write_text("\n".join(class_lines) + "\n", encoding="utf-8")
    (out_dir / "dex_strings.txt").write_text("\n".join(string_lines) + "\n", encoding="utf-8")

    ioc_lines: list[str] = []
    for label, pattern in IOC_PATTERNS.items():
        ioc_lines.append(f"\n===== {label} =====")
        hits = sorted({m.group() for s in all_strings for m in pattern.finditer(s)})
        ioc_lines.extend(hits)
    (out_dir / "ioc_hits.txt").write_text("\n".join(ioc_lines) + "\n", encoding="utf-8")

    print(f"Processed {len(dex_names)} DEX files; total unique strings: {len(all_strings)}")


if __name__ == "__main__":
    main()

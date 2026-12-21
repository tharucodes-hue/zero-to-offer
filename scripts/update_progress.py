"""Scan dsa/*/solutions/*.java and regenerate PROGRESS.md and README.md badge."""

from __future__ import annotations

import re
from collections import Counter
from pathlib import Path


REPO_ROOT = Path(__file__).resolve().parent.parent
DSA_DIR = REPO_ROOT / "dsa"
PROGRESS_FILE = REPO_ROOT / "PROGRESS.md"
README_FILE = REPO_ROOT / "README.md"

HEADER_FIELD_RE = re.compile(
    r"^\s*\*?\s*(Title|Platform|Difficulty|Date Solved)\s*:\s*(.*)$",
    re.IGNORECASE,
)
BADGE_RE = re.compile(
    r"(\[!\[Problems Solved\]\(https://img\.shields\.io/badge/Problems%20Solved-)\d+(-[a-zA-Z0-9_]+\)\]\(PROGRESS\.md\))"
)


def parse_solution_header(java_file: Path) -> dict[str, str]:
    """Extract Title, Platform, Difficulty, and Date Solved from the top comment."""
    info = {
        "title": java_file.stem,
        "platform": "",
        "difficulty": "Unknown",
        "date": "",
        "path": java_file.relative_to(REPO_ROOT).as_posix(),
    }

    try:
        lines = java_file.read_text(encoding="utf-8", errors="replace").splitlines()
    except OSError:
        return info

    for line in lines[:35]:
        match = HEADER_FIELD_RE.match(line)
        if not match:
            continue
        key = match.group(1).lower()
        val = match.group(2).strip()
        if key == "title" and val:
            info["title"] = val
        elif key == "platform" and val:
            info["platform"] = val
        elif key == "difficulty" and val:
            lower = val.lower()
            if "easy" in lower:
                info["difficulty"] = "Easy"
            elif "medium" in lower:
                info["difficulty"] = "Medium"
            elif "hard" in lower:
                info["difficulty"] = "Hard"
            else:
                info["difficulty"] = val
        elif key == "date solved" and val:
            info["date"] = val

    return info


def collect_solutions() -> tuple[list[str], dict[str, list[dict[str, str]]]]:
    """Collect all topic folders that have a solutions/ directory and their Java files."""
    topics: list[str] = []
    by_topic: dict[str, list[dict[str, str]]] = {}

    if not DSA_DIR.is_dir():
        return topics, by_topic

    for topic_dir in sorted(DSA_DIR.iterdir(), key=lambda p: p.name):
        if not topic_dir.is_dir():
            continue
        solutions_dir = topic_dir / "solutions"
        if not solutions_dir.is_dir():
            continue
        topic_name = topic_dir.name
        topics.append(topic_name)
        java_files = sorted(solutions_dir.glob("*.java"), key=lambda p: p.name)
        by_topic[topic_name] = [parse_solution_header(f) for f in java_files]

    return topics, by_topic


def generate_progress_markdown(
    topics: list[str],
    by_topic: dict[str, list[dict[str, str]]],
) -> tuple[str, int]:
    """Build PROGRESS.md contents and return (markdown, total_solved)."""
    all_solutions: list[dict[str, str]] = []
    for topic in topics:
        for item in by_topic[topic]:
            entry = dict(item)
            entry["topic"] = topic
            all_solutions.append(entry)

    total_solved = len(all_solutions)
    diff_counts = Counter(item["difficulty"] for item in all_solutions)

    lines: list[str] = [
        "# Progress Tracker",
        "",
        f"**Total Problems Solved:** {total_solved}",
        "",
        "## Solved by Difficulty",
        "",
        "| Difficulty | Solved |",
        "|---|---|",
        f"| Easy | {diff_counts.get('Easy', 0)} |",
        f"| Medium | {diff_counts.get('Medium', 0)} |",
        f"| Hard | {diff_counts.get('Hard', 0)} |",
    ]
    if diff_counts.get("Unknown", 0) > 0:
        lines.append(f"| Unknown | {diff_counts['Unknown']} |")

    lines.extend(
        [
            "",
            "## Solved by Topic",
            "",
            "| Topic | Solved |",
            "|---|---|",
        ]
    )
    for topic in topics:
        count = len(by_topic[topic])
        lines.append(f"| [{topic}](dsa/{topic}/) | {count} |")

    lines.extend(
        [
            "",
            "## Last 10 Solved",
            "",
            "| Date Solved | Problem | Platform | Difficulty | Topic | Solution |",
            "|---|---|---|---|---|---|",
        ]
    )

    recent = sorted(
        all_solutions,
        key=lambda x: (x["date"] or "0000-00-00", x["path"]),
        reverse=True,
    )[:10]

    if not recent:
        lines.append("| — | No solutions yet | — | — | — | — |")
    else:
        for item in recent:
            date_str = item["date"] if item["date"] else "—"
            platform_str = item["platform"] if item["platform"] else "—"
            filename = Path(item["path"]).name
            lines.append(
                f"| {date_str} | {item['title']} | {platform_str} | "
                f"{item['difficulty']} | {item['topic']} | [{filename}]({item['path']}) |"
            )

    lines.extend(
        [
            "",
            "## How to Update",
            "",
            "After adding new `.java` solution files under `dsa/<topic>/solutions/`, run:",
            "",
            "```bash",
            "python scripts/update_progress.py",
            "```",
            "",
            "This scans every `dsa/*/solutions/*.java` header comment, regenerates `PROGRESS.md`, "
            "and updates the solved-count badge in `README.md`.",
            "",
        ]
    )

    return "\n".join(lines), total_solved


def update_readme_badge(total_solved: int) -> bool:
    """Update the solved-count badge in README.md. Returns True if changed."""
    if not README_FILE.is_file():
        return False

    original = README_FILE.read_text(encoding="utf-8")
    updated, replacements = BADGE_RE.subn(rf"\g<1>{total_solved}\g<2>", original, count=1)
    if replacements == 0 or updated == original:
        return False

    README_FILE.write_text(updated, encoding="utf-8", newline="\n")
    return True


def main() -> None:
    topics, by_topic = collect_solutions()
    markdown, total_solved = generate_progress_markdown(topics, by_topic)
    PROGRESS_FILE.write_text(markdown, encoding="utf-8", newline="\n")
    badge_updated = update_readme_badge(total_solved)
    print(f"Updated PROGRESS.md ({total_solved} solved across {len(topics)} topics).")
    if badge_updated:
        print(f"Updated README.md badge to {total_solved}.")


if __name__ == "__main__":
    main()

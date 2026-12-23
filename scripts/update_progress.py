"""Scan dsa/*/solutions/*.java and regenerate PROGRESS.md and README.md badge."""

from __future__ import annotations

import re
from collections import Counter
from pathlib import Path


REPO_ROOT = Path(__file__).resolve().parent.parent
DSA_DIR = REPO_ROOT / "dsa"
PROGRESS_FILE = REPO_ROOT / "PROGRESS.md"
README_FILE = REPO_ROOT / "README.md"

STATUS_ORDER = (
    "Attempted",
    "Solved independently",
    "Re-solved after one week",
    "Interview-ready",
)
SOLVED_STATUSES = {
    "Solved independently",
    "Re-solved after one week",
    "Interview-ready",
}
STATUS_ALIASES = {
    "attempted": "Attempted",
    "solved independently": "Solved independently",
    "re-solved after one week": "Re-solved after one week",
    "resolved after one week": "Re-solved after one week",
    "interview-ready": "Interview-ready",
    "interview ready": "Interview-ready",
}

HEADER_FIELD_RE = re.compile(
    r"^\s*\*?\s*(Title|Platform|Difficulty|Status|Date Solved)\s*:\s*(.*)$",
    re.IGNORECASE,
)
BADGE_RE = re.compile(
    r"(\[!\[Problems Solved\]\(https://img\.shields\.io/badge/Problems%20Solved-)\d+(-[a-zA-Z0-9_]+\)\]\(PROGRESS\.md\))"
)


def normalize_status(raw: str) -> str:
    """Map raw Status header text to one of the four canonical statuses."""
    cleaned = re.sub(r"\s+", " ", raw.strip().lower())
    return STATUS_ALIASES.get(cleaned, "Attempted")


def parse_solution_header(java_file: Path) -> dict[str, str]:
    """Extract Title, Platform, Difficulty, Status, and Date Solved from header."""
    info = {
        "title": java_file.stem,
        "platform": "",
        "difficulty": "Unknown",
        "status": "Attempted",
        "date": "",
        "path": java_file.relative_to(REPO_ROOT).as_posix(),
    }

    try:
        lines = java_file.read_text(encoding="utf-8", errors="replace").splitlines()
    except OSError:
        return info

    for line in lines[:40]:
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
        elif key == "status" and val:
            info["status"] = normalize_status(val)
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
    """Build PROGRESS.md contents and return (markdown, independently_solved_count)."""
    all_entries: list[dict[str, str]] = []
    for topic in topics:
        for item in by_topic[topic]:
            entry = dict(item)
            entry["topic"] = topic
            all_entries.append(entry)

    solved_entries = [e for e in all_entries if e["status"] in SOLVED_STATUSES]
    attempted_entries = [e for e in all_entries if e["status"] == "Attempted"]

    solved_count = len(solved_entries)
    attempted_count = len(attempted_entries)
    total_files = len(all_entries)

    status_counts = Counter(e["status"] for e in all_entries)
    solved_diff_counts = Counter(e["difficulty"] for e in solved_entries)
    attempted_diff_counts = Counter(e["difficulty"] for e in attempted_entries)

    lines: list[str] = [
        "# Progress Tracker",
        "",
        f"- **Independently Solved (Badge Count):** {solved_count}",
        f"- **Attempted (In Progress, Excluded from Badge):** {attempted_count}",
        f"- **Total Solution Files:** {total_files}",
        "",
        "## Breakdown by Status",
        "",
        "| Status | Count | Counts Toward Badge? |",
        "|---|---|---|",
    ]
    for status in STATUS_ORDER:
        counts_for_badge = "Yes" if status in SOLVED_STATUSES else "No"
        lines.append(f"| {status} | {status_counts.get(status, 0)} | {counts_for_badge} |")

    lines.extend(
        [
            "",
            "## Solved by Difficulty",
            "",
            "| Difficulty | Independently Solved | Attempted |",
            "|---|---|---|",
            f"| Easy | {solved_diff_counts.get('Easy', 0)} | {attempted_diff_counts.get('Easy', 0)} |",
            f"| Medium | {solved_diff_counts.get('Medium', 0)} | {attempted_diff_counts.get('Medium', 0)} |",
            f"| Hard | {solved_diff_counts.get('Hard', 0)} | {attempted_diff_counts.get('Hard', 0)} |",
        ]
    )
    if solved_diff_counts.get("Unknown", 0) > 0 or attempted_diff_counts.get("Unknown", 0) > 0:
        lines.append(
            f"| Unknown | {solved_diff_counts.get('Unknown', 0)} | {attempted_diff_counts.get('Unknown', 0)} |"
        )

    lines.extend(
        [
            "",
            "## Solved by Topic",
            "",
            "| Topic | Independently Solved | Attempted |",
            "|---|---|---|",
        ]
    )
    for topic in topics:
        entries = by_topic[topic]
        topic_solved = sum(1 for e in entries if e["status"] in SOLVED_STATUSES)
        topic_attempted = sum(1 for e in entries if e["status"] == "Attempted")
        lines.append(f"| [{topic}](dsa/{topic}/) | {topic_solved} | {topic_attempted} |")

    lines.extend(
        [
            "",
            "## Last 10 Independently Solved",
            "",
            "| Date Solved | Problem | Platform | Difficulty | Status | Topic | Solution |",
            "|---|---|---|---|---|---|---|",
        ]
    )

    recent_solved = sorted(
        solved_entries,
        key=lambda x: (x["date"] or "0000-00-00", x["path"]),
        reverse=True,
    )[:10]

    if not recent_solved:
        lines.append("| — | No independently solved problems yet | — | — | — | — | — |")
    else:
        for item in recent_solved:
            date_str = item["date"] if item["date"] else "—"
            platform_str = item["platform"] if item["platform"] else "—"
            filename = Path(item["path"]).name
            lines.append(
                f"| {date_str} | {item['title']} | {platform_str} | "
                f"{item['difficulty']} | {item['status']} | {item['topic']} | "
                f"[{filename}]({item['path']}) |"
            )

    if attempted_entries:
        lines.extend(
            [
                "",
                "## Currently Attempted (Needs Independent Re-Solve)",
                "",
                "| Date | Problem | Platform | Difficulty | Topic | Solution |",
                "|---|---|---|---|---|---|",
            ]
        )
        for item in sorted(attempted_entries, key=lambda x: (x["date"] or "0000-00-00", x["path"]), reverse=True):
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
            "Each `.java` header comment under `dsa/<topic>/solutions/` uses `Status:` with one of four values:",
            "- `Attempted` (in progress or needed hints — excluded from the solved badge)",
            "- `Solved independently` (solved from scratch without help — counted in the badge)",
            "- `Re-solved after one week` (re-solved cleanly a week later — counted in the badge)",
            "- `Interview-ready` (can explain, code, test, and analyze out loud — counted in the badge)",
            "",
            "After adding or updating solution files, run:",
            "",
            "```bash",
            "python scripts/update_progress.py",
            "```",
            "",
            "This scans every `dsa/*/solutions/*.java` header comment, regenerates `PROGRESS.md`, "
            "and updates the solved-count badge in `README.md` with independently solved problems only.",
            "",
        ]
    )

    return "\n".join(lines), solved_count


def update_readme_badge(solved_count: int) -> bool:
    """Update the solved-count badge in README.md. Returns True if changed."""
    if not README_FILE.is_file():
        return False

    original = README_FILE.read_text(encoding="utf-8")
    updated, replacements = BADGE_RE.subn(rf"\g<1>{solved_count}\g<2>", original, count=1)
    if replacements == 0 or updated == original:
        return False

    README_FILE.write_text(updated, encoding="utf-8", newline="\n")
    return True


def main() -> None:
    topics, by_topic = collect_solutions()
    markdown, solved_count = generate_progress_markdown(topics, by_topic)
    PROGRESS_FILE.write_text(markdown, encoding="utf-8", newline="\n")
    badge_updated = update_readme_badge(solved_count)
    print(f"Updated PROGRESS.md ({solved_count} independently solved across {len(topics)} topics).")
    if badge_updated:
        print(f"Updated README.md badge to {solved_count}.")


if __name__ == "__main__":
    main()

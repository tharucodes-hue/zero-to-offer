# Q1 Project: StudyLog CLI (Java 17)

A command-line spaced-repetition and DSA problem tracker built in **Java 17** with clean object-oriented boundaries, strict input validation, custom exceptions, CSV persistence, and **JUnit 5** unit tests.

## 1. Requirements and Scope
- Log DSA problems with `title`, `topic`, `difficulty`, `status`, and optional `notes`.
- Enforce the repository's 4-stage mastery status (`Attempted`, `Solved independently`, `Re-solved after one week`, `Interview-ready`).
- Automatically schedule spaced-repetition review dates (+1 day for `Attempted`, +7 days for `Solved independently`, +14 days for `Re-solved after one week`).
- Support filtering by topic/status, listing problems due for review, and printing summary counts.
- **Non-goals for v1:** interactive TUI menus, cloud sync, or multi-user authentication.

## 2. Architecture & Package Design
```text
src/main/java/com/tharucodes/studylog/
├── model/       Difficulty, ProblemStatus, ProblemEntry (immutable record)
├── exception/   InvalidInputException, StorageException
├── validation/  InputValidator (length, blank, ID, and date checks)
├── storage/     ProblemRepository interface + CsvProblemRepository (RFC-4180 escaping)
├── service/     StudyLogService + StudySummary (business rules & review scheduling)
└── cli/         StudyLogCli (flag parser, exit codes, table formatter) + Main
```

## 3. Implementation Highlights
- **OOP separation:** `StudyLogService` depends on the `ProblemRepository` interface rather than file I/O directly, making unit testing and future database/JSON backends straightforward.
- **Input validation & exceptions:** Blank titles, oversized notes, unknown IDs, malformed dates, and invalid statuses fail fast with `InvalidInputException` and exit code `1`; malformed CSV rows raise `StorageException`.
- **CSV escaping:** Notes containing commas or double quotes round-trip safely without breaking column alignment.

## 4. Unit Tests (JUnit 5)
Located under `src/test/java/com/tharucodes/studylog/`:
- `InputValidatorTest` — boundary lengths, invalid IDs, and date format validation
- `CsvProblemRepositoryTest` — round-trip persistence with quoted commas and corrupted CSV detection (`@TempDir`)
- `StudyLogServiceTest` — duplicate prevention, 7-day spaced-repetition scheduling, due-date filtering, and summary metrics
- `StudyLogCliTest` — end-to-end CLI command execution, table output, and exit-code error handling

## 5. Setup & Usage Instructions

### Prerequisites
- Java 17+
- Maven 3.8+ (or IntelliJ IDEA bundled Maven)

### Run JUnit Tests
```bash
cd projects/q1-cli-tool
mvn test
```

### Compile and Run CLI
```bash
cd projects/q1-cli-tool
mvn compile
mvn exec:java -Dexec.mainClass="com.tharucodes.studylog.cli.Main" -Dexec.args="help"
```

Or run directly with `java -cp target/classes com.tharucodes.studylog.cli.Main`:
```bash
java -cp target/classes com.tharucodes.studylog.cli.Main add --title "Two Sum" --topic "arrays-and-hashing" --difficulty Easy --status solved --notes "HashMap complement lookup"
java -cp target/classes com.tharucodes.studylog.cli.Main list
java -cp target/classes com.tharucodes.studylog.cli.Main review --date 2027-01-15
java -cp target/classes com.tharucodes.studylog.cli.Main promote --id 1 --status resolved
java -cp target/classes com.tharucodes.studylog.cli.Main stats
```

## 6. Demo and Lessons Learned
- [ ] Record Q1 demo video walking through the package design, CLI commands, and JUnit suite.
- **Key design lessons:** Separating `ProblemRepository` from `StudyLogService` and injecting `java.time.Clock` keeps spaced-repetition date tests completely deterministic.

package com.tharucodes.studylog.cli;

import com.tharucodes.studylog.exception.InvalidInputException;
import com.tharucodes.studylog.exception.StorageException;
import com.tharucodes.studylog.model.ProblemEntry;
import com.tharucodes.studylog.model.ProblemStatus;
import com.tharucodes.studylog.service.StudyLogService;
import com.tharucodes.studylog.service.StudySummary;
import com.tharucodes.studylog.validation.InputValidator;

import java.io.PrintStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Command-line dispatcher handling argument parsing, error reporting, and formatted output.
 */
public class StudyLogCli {

    private final StudyLogService service;
    private final PrintStream out;
    private final PrintStream err;

    public StudyLogCli(StudyLogService service, PrintStream out, PrintStream err) {
        this.service = service;
        this.out = out;
        this.err = err;
    }

    public int run(String[] args) {
        if (args == null || args.length == 0) {
            printUsage();
            return 0;
        }

        String command = args[0].trim().toLowerCase();
        try {
            Map<String, String> flags = parseFlags(args, 1);
            return switch (command) {
                case "add" -> handleAdd(flags);
                case "list" -> handleList(flags);
                case "promote" -> handlePromote(flags);
                case "review" -> handleReview(flags);
                case "stats" -> handleStats();
                case "help", "--help", "-h" -> {
                    printUsage();
                    yield 0;
                }
                default -> {
                    err.println("Unknown command: " + command);
                    printUsage();
                    yield 1;
                }
            };
        } catch (InvalidInputException | StorageException ex) {
            err.println("Error: " + ex.getMessage());
            return 1;
        }
    }

    private int handleAdd(Map<String, String> flags) {
        ProblemEntry created = service.addProblem(
                flags.get("title"),
                flags.get("topic"),
                flags.get("difficulty"),
                flags.get("status"),
                flags.get("notes"));
        out.printf("Added #%d: %s [%s | %s | %s] (next review: %s)%n",
                created.id(),
                created.title(),
                created.topic(),
                created.difficulty().label(),
                created.status().label(),
                created.nextReviewDate() == null ? "—" : created.nextReviewDate());
        return 0;
    }

    private int handleList(Map<String, String> flags) {
        String topic = flags.get("topic");
        String statusRaw = flags.get("status");
        ProblemStatus statusFilter = (statusRaw == null || statusRaw.isBlank())
                ? null
                : ProblemStatus.parse(statusRaw);

        List<ProblemEntry> entries = service.listProblems(topic, statusFilter);
        printTable(entries, "No matching problems logged yet.");
        return 0;
    }

    private int handlePromote(Map<String, String> flags) {
        int id = InputValidator.parsePositiveId(flags.get("id"));
        ProblemEntry updated = service.updateStatus(id, flags.get("status"));
        out.printf("Updated #%d (%s) -> %s (next review: %s)%n",
                updated.id(),
                updated.title(),
                updated.status().label(),
                updated.nextReviewDate() == null ? "—" : updated.nextReviewDate());
        return 0;
    }

    private int handleReview(Map<String, String> flags) {
        LocalDate asOf = InputValidator.parseDateOrDefault(flags.get("date"), null);
        List<ProblemEntry> due = service.listDueForReview(asOf);
        printTable(due, "No problems due for spaced-repetition review.");
        return 0;
    }

    private int handleStats() {
        StudySummary summary = service.getSummary();
        out.println("StudyLog Summary");
        out.println("----------------");
        out.println("Total logged:          " + summary.totalLogged());
        out.println("Independently solved:  " + summary.independentlySolved());
        out.println("Attempted (in prog):   " + summary.attempted());
        out.println("Re-solved after 1 wk:  " + summary.reSolvedAfterWeek());
        out.println("Interview-ready:       " + summary.interviewReady());
        out.println("Due for review today:  " + summary.dueForReview());
        return 0;
    }

    private void printTable(List<ProblemEntry> entries, String emptyMessage) {
        if (entries.isEmpty()) {
            out.println(emptyMessage);
            return;
        }
        out.printf("%-4s %-28s %-20s %-8s %-24s %-12s%n",
                "ID", "Title", "Topic", "Diff", "Status", "Next Review");
        out.println("-".repeat(102));
        for (ProblemEntry e : entries) {
            out.printf("%-4d %-28s %-20s %-8s %-24s %-12s%n",
                    e.id(),
                    truncate(e.title(), 28),
                    truncate(e.topic(), 20),
                    e.difficulty().label(),
                    e.status().label(),
                    e.nextReviewDate() == null ? "—" : e.nextReviewDate().toString());
        }
    }

    private static String truncate(String text, int max) {
        if (text.length() <= max) {
            return text;
        }
        return text.substring(0, max - 3) + "...";
    }

    private static Map<String, String> parseFlags(String[] args, int startIdx) {
        Map<String, String> flags = new HashMap<>();
        for (int i = startIdx; i < args.length; i++) {
            String token = args[i];
            if (!token.startsWith("--") || token.length() <= 2) {
                throw new InvalidInputException("Unexpected argument '" + token + "'. Expected --key value.");
            }
            String key = token.substring(2).toLowerCase();
            if (i + 1 >= args.length) {
                throw new InvalidInputException("Missing value for flag --" + key + ".");
            }
            String value = args[++i];
            flags.put(key, value);
        }
        return flags;
    }

    private void printUsage() {
        out.println("StudyLog CLI — Zero to Offer Spaced-Repetition Tracker");
        out.println("Usage:");
        out.println("  add     --title <name> --topic <topic> --difficulty <Easy|Medium|Hard> [--status <status>] [--notes <text>]");
        out.println("  list    [--topic <topic>] [--status <attempted|solved|resolved|ready>]");
        out.println("  promote --id <id> --status <attempted|solved|resolved|ready>");
        out.println("  review  [--date YYYY-MM-DD]");
        out.println("  stats");
        out.println("  help");
    }
}

package com.tharucodes.studylog.cli;

import com.tharucodes.studylog.service.StudyLogService;
import com.tharucodes.studylog.storage.CsvProblemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudyLogCliTest {

    @TempDir
    Path tempDir;

    private ByteArrayOutputStream stdout;
    private ByteArrayOutputStream stderr;
    private StudyLogCli cli;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(Instant.parse("2027-01-10T09:00:00Z"), ZoneOffset.UTC);
        StudyLogService service = new StudyLogService(
                new CsvProblemRepository(tempDir.resolve("cli.csv")), clock);
        stdout = new ByteArrayOutputStream();
        stderr = new ByteArrayOutputStream();
        cli = new StudyLogCli(
                service,
                new PrintStream(stdout, true, StandardCharsets.UTF_8),
                new PrintStream(stderr, true, StandardCharsets.UTF_8));
    }

    @Test
    void addPromoteListAndStatsCommandsWorkEndToEnd() {
        assertEquals(0, cli.run(new String[] {
                "add", "--title", "Two Sum", "--topic", "arrays-and-hashing",
                "--difficulty", "Easy", "--status", "solved"
        }));
        assertEquals(0, cli.run(new String[] {"promote", "--id", "1", "--status", "resolved"}));
        assertEquals(0, cli.run(new String[] {"list"}));
        assertEquals(0, cli.run(new String[] {"stats"}));

        String out = stdout.toString(StandardCharsets.UTF_8);
        assertTrue(out.contains("Two Sum"));
        assertTrue(out.contains("Re-solved after one week"));
        assertTrue(out.contains("Independently solved:  1"));
    }

    @Test
    void invalidCommandOrArgumentsReturnNonZeroExitCode() {
        assertEquals(1, cli.run(new String[] {"unknown-cmd"}));
        assertEquals(1, cli.run(new String[] {"add", "--title", "", "--topic", "arrays", "--difficulty", "Easy"}));
        assertEquals(1, cli.run(new String[] {"promote", "--id", "abc", "--status", "solved"}));

        String err = stderr.toString(StandardCharsets.UTF_8);
        assertTrue(err.contains("Unknown command"));
        assertTrue(err.contains("Error:"));
    }
}

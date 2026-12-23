package com.tharucodes.studylog.cli;

import com.tharucodes.studylog.service.StudyLogService;
import com.tharucodes.studylog.storage.CsvProblemRepository;

import java.nio.file.Path;

/**
 * Application entry point storing study records in ./data/studylog.csv (or STUDYLOG_FILE env var).
 */
public class Main {

    public static void main(String[] args) {
        String customPath = System.getenv("STUDYLOG_FILE");
        Path storagePath = (customPath != null && !customPath.isBlank())
                ? Path.of(customPath)
                : Path.of("data", "studylog.csv");

        CsvProblemRepository repository = new CsvProblemRepository(storagePath);
        StudyLogService service = new StudyLogService(repository);
        StudyLogCli cli = new StudyLogCli(service, System.out, System.err);

        int exitCode = cli.run(args);
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }
}

package org.liquidator.service;

import org.liquidator.state.State;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.liquidator.utility.DefinitionConstants.ARCHIVAL_PATH;
import static org.liquidator.utility.DefinitionConstants.NOTE_FILES;
import static org.liquidator.utility.DefinitionConstants.SOLUTION_CLASSES;

public class ArchiveService {
    public static void startContest(List<String> contest) throws IOException {
        Path contestPath = createArchivePath(contest);
        Files.createDirectories(contestPath);
        State.setArchivePath(contestPath);
    }

    public static void createProblem(String problemName) throws IOException {
        Path problemPath = Paths.get(State.getArchivePath() + "/" + problemName);

        Files.createDirectories(problemPath);
        createSolutionClasses(problemPath);
        createNoteFiles(problemPath);
    }

    private static Path createArchivePath(List<String> contest) {
        return Paths.get(ARCHIVAL_PATH + "/" + String.join("/", contest));
    }

    private static void createSolutionClasses(Path problemPath) throws IOException {
        for (String fileName: SOLUTION_CLASSES) {
            Files.copy(State.getContestMainClassPath(), Paths.get(problemPath.toString(), fileName));
        }
    }

    private static void createNoteFiles(Path problemPath) throws IOException {
        for (String fileName: NOTE_FILES) {
            Files.createFile(Paths.get(problemPath.toString(), fileName));
        }
    }
}

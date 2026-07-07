package org.liquidator.service;

import org.liquidator.state.StateRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import static org.liquidator.utility.DefinitionConstants.*;

public class ArchiveService {
    private final StateRepository stateRepository;

    public ArchiveService(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    public void startContest(List<String> contest) throws IOException {
        Path contestPath = createArchivePath(contest);
        Files.createDirectories(contestPath);
        stateRepository.save(contestPath);
    }

    public void createProblem(String problemName) throws IOException {
        Path problemPath = Paths.get(stateRepository.load() + "/" + problemName);

        Files.createDirectories(problemPath);
        createSolutionClasses(problemPath);
        createNoteFiles(problemPath);
    }

    private static Path createArchivePath(List<String> contest) {
        return Paths.get(ARCHIVAL_PATH + "/" + String.join("/", contest));
    }

    private static void createSolutionClasses(Path problemPath) throws IOException {
        for (String fileName: SOLUTION_CLASSES) {
            Files.copy(Paths.get(MAIN_CLASS_PATH), Paths.get(problemPath.toString(), fileName),
                    StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static void createNoteFiles(Path problemPath) throws IOException {
        for (String fileName: NOTE_FILES) {
            Path filePath = Paths.get(problemPath.toString(), fileName);
            if (!Files.exists(filePath)) {
                Files.createFile(filePath);
            }
        }
    }
}

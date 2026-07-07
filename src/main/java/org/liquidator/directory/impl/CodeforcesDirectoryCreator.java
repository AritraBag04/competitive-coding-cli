package org.liquidator.directory.impl;

import org.liquidator.directory.DirectoryCreator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.liquidator.utility.DefinitionConstants.ARCHIVAL_PATH;
import static org.liquidator.utility.DefinitionConstants.MAIN_CLASS_PATH;
import static org.liquidator.utility.PathBuilderUtil.buildFinalPath;

public class CodeforcesDirectoryCreator implements DirectoryCreator {
    private static final String CODEFORCES_PATH = ARCHIVAL_PATH + "/codeforces/";

    @Override
    public void createDirectory(String... args) throws IOException {
        Files.createDirectories(Paths.get(buildFinalPath(CODEFORCES_PATH, args)));
    }

    @Override
    public void createFiles(String problem) throws IOException {
        Path mainClassPath = Paths.get(MAIN_CLASS_PATH);

        Files.copy(mainClassPath, createPath("Solution.java", problem));
        Files.copy(mainClassPath, createPath("Review.java", problem));
    }

    private static Path createPath(String className, String problem) {
        return Path.of(CODEFORCES_PATH + "/" + problem + "/" + className);
    }
}

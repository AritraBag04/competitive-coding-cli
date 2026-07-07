package org.liquidator.directory.impl;

import org.liquidator.directory.DirectoryCreator;

import java.io.IOException;

import static org.liquidator.utility.DefinitionConstants.ARCHIVAL_PATH;
import static org.liquidator.utility.PathBuilderUtil.buildFinalPath;
import static org.liquidator.utility.RunCommand.runCommand;

public class PracticeDirectoryCreator implements DirectoryCreator {
    private static final String PRACTICE_PATH = ARCHIVAL_PATH + "/practice";

    @Override
    public void createDirectory(String ...args) throws IOException {
        runCommand("mkdir " + buildFinalPath(PRACTICE_PATH, args));
    }

    @Override
    public void createFiles(String problem) throws IOException {

    }
}

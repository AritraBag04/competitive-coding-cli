package org.liquidator.directory.impl;

import org.liquidator.directory.DirectoryCreator;

import java.io.IOException;

import static org.liquidator.utility.DefinitionConstants.ARCHIVAL_PATH;
import static org.liquidator.utility.PathBuilderUtil.buildFinalPath;
import static org.liquidator.utility.RunCommand.runCommand;

public class CsesDirectoryCreator implements DirectoryCreator {
    private static final String CSES_PATH = ARCHIVAL_PATH + "/CSES";

    @Override
    public void createDirectory(String ...args) throws IOException {
        runCommand("mkdir " + buildFinalPath(CSES_PATH, args));
    }

    @Override
    public void createFiles(String problem) throws IOException {

    }
}

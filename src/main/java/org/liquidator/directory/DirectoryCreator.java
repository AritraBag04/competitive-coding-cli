package org.liquidator.directory;

import java.io.IOException;

public interface DirectoryCreator {
    void createDirectory(String ...args) throws IOException;
    void createFiles(String problem) throws IOException;
}

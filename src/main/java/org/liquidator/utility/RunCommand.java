package org.liquidator.utility;

import java.io.IOException;

public class RunCommand {
    public static void runCommand(String command) throws IOException {
        new ProcessBuilder().command(command).start();
    }
}

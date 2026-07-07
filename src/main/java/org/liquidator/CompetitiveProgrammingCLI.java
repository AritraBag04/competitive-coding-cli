package org.liquidator;

import org.liquidator.cp.ProblemCommand;
import org.liquidator.cp.StartCommand;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name = "cp", mixinStandardHelpOptions = true, version = "cp 1.0",
        description = "Creates the directories to archive for competitive coding")
public class CompetitiveProgrammingCLI {

    public static void main(String ...args) {
        @SuppressWarnings("InstantiationOfUtilityClass")
        CommandLine cmd = new CommandLine(new CompetitiveProgrammingCLI())
                .addSubcommand("start", new StartCommand())
                .addSubcommand("problem", new ProblemCommand());

        cmd.setExecutionStrategy(new CommandLine.RunLast());

        int exitCode = cmd.execute(args);
        System.exit(exitCode);
    }
}

package org.liquidator;

import org.liquidator.cp.ProblemCommand;
import org.liquidator.cp.StartCommand;
import org.liquidator.service.ArchiveService;
import org.liquidator.state.StateRepository;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name = "cpcli", mixinStandardHelpOptions = true, version = "cp 1.0",
        description = "Creates the directories to archive for competitive coding")
public class CompetitiveProgrammingCLI {

    public static void main(String ...args) {
        StateRepository stateRepository = new StateRepository();
        ArchiveService archiveService = new ArchiveService(stateRepository);

        @SuppressWarnings("InstantiationOfUtilityClass")
        CommandLine cmd = new CommandLine(new CompetitiveProgrammingCLI())
                .addSubcommand("start", new StartCommand(archiveService))
                .addSubcommand("problem", new ProblemCommand(archiveService));

        cmd.setExecutionStrategy(new CommandLine.RunLast());

        int exitCode = cmd.execute(args);
        System.exit(exitCode);
    }
}

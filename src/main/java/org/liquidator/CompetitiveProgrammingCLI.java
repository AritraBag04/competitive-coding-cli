package org.liquidator;

import org.liquidator.directory.DirectoryCreator;
import org.liquidator.directory.impl.CodeforcesDirectoryCreator;
import org.liquidator.directory.impl.CsesDirectoryCreator;
import org.liquidator.directory.impl.PracticeDirectoryCreator;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

import java.util.concurrent.Callable;

@Command(name = "cp", mixinStandardHelpOptions = true, version = "cp 1.0",
        description = "Creates the directories to archive for competitive coding")
public class CompetitiveProgrammingCLI implements Callable<Integer> {
    @Option(names = {"-s", "--start"}, description = "The command is start contest")
    private boolean isStart;

    @Option(names = {"-pl", "--platform"}, description = "Platform for the contest")
    private String platform;

    @Parameters(description = "Contest path")
    private String[] contest;

    @Option(names = {"-p", "--problem"}, description = "The command is create problem")
    private boolean isProblem;

    @Parameters(description = "Problem name")
    private String problem;

    private DirectoryCreator directoryCreator;

    private void setDirectoryCreator(DirectoryCreator directoryCreator) {
        this.directoryCreator = directoryCreator;
    }

    @Override
    public Integer call() throws Exception {
        selectPlatformDirectoryCreator();

        if (isStart && isProblem) {
            throw new IllegalArgumentException("Can't start a contest and create a problem at the same time");
        }

        if (isStart) {
            directoryCreator.createDirectory(contest);
        } else if (isProblem) {
            directoryCreator.createFiles(problem);
        }
        return 0;
    }

    private void selectPlatformDirectoryCreator() throws IllegalArgumentException {
        if (directoryCreator != null) {
            return;
        }

        switch (platform.toLowerCase()) {
            case "codeforces":
                setDirectoryCreator(new CodeforcesDirectoryCreator());
                break;
            case "cses":
                setDirectoryCreator(new CsesDirectoryCreator());
                break;
            case "practice":
                setDirectoryCreator(new PracticeDirectoryCreator());
                break;
            default:
                throw new IllegalArgumentException("Not a supported platform");
        }

    }

    public static void main(String ...args) {
        int exitCode = new CommandLine(
                new CompetitiveProgrammingCLI()
            ).execute(args);

        System.exit(exitCode);
    }
}

package org.liquidator.cp;

import org.liquidator.service.ArchiveService;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;
import tools.jackson.core.JacksonException;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;

@Command(name = "start", description = "Start creating the contest and required directories")
public class StartCommand implements Callable<Integer>  {
    @Parameters
    private List<String> contest;

    private final ArchiveService archiveService;

    public StartCommand(ArchiveService archiveService) {
        this.archiveService = archiveService;
    }

    @Override
    public Integer call() throws Exception {
        archiveService.startContest(contest);
        return 0;
    }
}

package org.liquidator.cp;

import org.liquidator.service.ArchiveService;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Command;

import java.util.concurrent.Callable;

@Command(name = "problem", description = "Create the files for a specific problem")
public class ProblemCommand implements Callable<Integer>  {
    @Parameters(index = "0", description = "Problem name")
    private String problemName;

    @Override
    public Integer call() throws Exception {
        ArchiveService.createProblem(problemName);
        return 0;
    }
}

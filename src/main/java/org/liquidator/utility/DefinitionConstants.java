package org.liquidator.utility;

import java.util.List;

public class DefinitionConstants {
    private static final String BASE_PATH = System.getProperty("user.home") + "/Projects";
    public static final String ARCHIVAL_PATH = BASE_PATH + "/competitive-coding-archive";

    public static final String STATE_JSON_PATH =
            System.getProperty("user.home") + "/competitive-coding-cli/state/state.json";

    private static final String COMPETITIVE_CODING_PATH = BASE_PATH + "/competitive-coding";
    public static final String MAIN_CLASS_PATH = COMPETITIVE_CODING_PATH + "/Main.java";

    public static final List<String> FILES_TO_BE_CREATED = List.of("Solution.java", "Review.java", "notes.md");
    public static final List<String> SOLUTION_CLASSES = FILES_TO_BE_CREATED.subList(0, 2);
    public static final List<String> NOTE_FILES = FILES_TO_BE_CREATED.subList(2, FILES_TO_BE_CREATED.size());
}

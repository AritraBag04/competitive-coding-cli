package org.liquidator.state;

import org.liquidator.utility.DefinitionConstants;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

public class State {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private static final Path stateJsonPath = Paths.get(DefinitionConstants.STATE_JSON_PATH);
    private static final Path mainClassPath = Paths.get(DefinitionConstants.MAIN_CLASS_PATH);

    public static Path getContestMainClassPath() {
        return mainClassPath;
    }

    public static Path getArchivePath() throws IOException {
        Map<String, Object> pathMap= OBJECT_MAPPER.readValue(
                Files.readString(stateJsonPath),
                new TypeReference<>() {}
            );

        return Paths.get((String) pathMap.get("archivePath"));
    }

    public static void setArchivePath(Path archivePath) throws IOException {
        Files.write(stateJsonPath, createJsonFileContents(archivePath).getBytes());
    }

    private static String createJsonFileContents(Path archivePath) {
        return "{\"archivePath\":\""+ archivePath.toString() +"\"}";
    }
}

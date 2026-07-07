package org.liquidator.state;

import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.liquidator.utility.DefinitionConstants.STATE_JSON_PATH;

public class StateRepository {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private static final Path stateJsonPath = Paths.get(STATE_JSON_PATH);

    public Path load() throws JacksonException {
        ArchiveState archiveState = OBJECT_MAPPER.readValue(stateJsonPath, new TypeReference<>() {});
        return archiveState.archivePath();
    }

    public void save(Path archivePath) throws JacksonException {
        OBJECT_MAPPER.writeValue(stateJsonPath, new ArchiveState(archivePath));
    }
}

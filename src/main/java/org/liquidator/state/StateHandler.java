package org.liquidator.state;

public class StateHandler {
    private final String directory;

    private StateHandler(String directory) {
        this.directory = directory;
    }

    public String getDirectory() {
        return directory;
    }

    public static StateHandler valueOf(String directory) {
        return new StateHandler(directory);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof StateHandler)) {
            return false;
        }
        return directory.equals(((StateHandler) object).getDirectory());
    }
}

package org.liquidator.utility;

import java.util.Arrays;
import java.util.stream.Collectors;

public class PathBuilderUtil {
    public static String buildFinalPath(String basePath, String ...args) {
        return Arrays.stream(args).collect(Collectors.joining("/", basePath, ""));
    }
}

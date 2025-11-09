package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;

public class LevelFilesLoader {

    private static final String IN = ".in";
    private static final String OUT = ".out";
    private static final String GAMES = "games/";
    private static final String EXAMPLE = "_example";
    private final String rootPath;
    private final String game;
    private final int level;

    LevelFilesLoader(String rootPath, String game, int level) {
        this.rootPath = rootPath;
        this.game = game;
        this.level = level;
        initializeLevel();
    }

    SublevelFiles loadSublevel(int sublevel) {
        File inputFile = new File(buildSublevelPath(sublevel) + IN);
        if (inputFile.exists()) {
            File outputFile = new File(buildSublevelPath(sublevel) + OUT);
            deleteOutputFileIfNeeded(outputFile);
            try {
                return new SublevelFiles(inputFile, new FileOutputStream(outputFile));
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalStateException("Missing input file: " + inputFile.getAbsolutePath());
        }
    }

    private void deleteOutputFileIfNeeded(File outputFile) {
        if (outputFile.exists()) {
            boolean deleted = outputFile.delete();
            if (!deleted) {
                throw new IllegalStateException("Cannot delete existed output: " + outputFile.getAbsolutePath());
            }
        }
    }

    private void initializeLevel() {
        File file = new File(buildSublevelPath(0) + IN);
        if (!file.exists()) {
            initialize0LevelFromExample();
        }
    }

    private void initialize0LevelFromExample() {
        File file = new File(buildLevelPath() + EXAMPLE + IN);
        if (!file.exists()) {
            throw new IllegalStateException("Missing example file: " + file.getAbsolutePath());
        } else {
            try {
                Files.copy(file.toPath(), new File(buildSublevelPath(0) + IN).toPath());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }

    private String buildGamePath() {
        return rootPath + GAMES + game + "/";
    }

    private String buildLevelPath() {
        return buildGamePath() + "level" + level + "/level" + level;
    }

    private String buildSublevelPath(int sublevel) {
        return buildLevelPath() + "_" + sublevel;
    }
}

package org.example;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;

public record SublevelFiles(File inputFile, FileOutputStream output) {

    public InputLines inputLines() {
        try {
            return new InputLines(Files.readAllLines(inputFile.toPath()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void write(String string) {
        try {
            output.write(string.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void writeLine(String string) {
        write(string);
        newLine();
    }

    public void newLine() {
        write("\n");
    }

    public void close() {
        try {
            output.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

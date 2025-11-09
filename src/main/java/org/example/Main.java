package org.example;

public class Main {

    public static final String ROOT = "C:/Users/Dawid/IdeaProjects/CodingContest/";

    static void main() {
        new Main().run();
    }

    void run() {
        LevelFilesLoader filesLoader = new LevelFilesLoader(ROOT, "roomPlanner", 1);

        int startSublevel = 0;
        int endSublevel = 5;

        for (int sublevel = startSublevel; sublevel <= endSublevel; sublevel++) {
            runSublevel(sublevel, filesLoader);
        }
    }

    private void runSublevel(int sublevel, LevelFilesLoader filesLoader) {
        SublevelFiles sublevelFiles = filesLoader.loadSublevel(sublevel);

        System.out.println(sublevelFiles.inputLines().getInputLines().size());
        sublevelFiles.writeLine("test " + sublevel);
        sublevelFiles.close();
    }
}

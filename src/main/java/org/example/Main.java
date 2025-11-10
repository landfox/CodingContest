package org.example;

import org.example.game.Context;
import org.example.game.Level4;
import org.example.game.Parser;

public class Main {

    public static final String ROOT = "C:/Users/Dawid/IdeaProjects/CodingContest/";

    static void main() {
        new Main().run();
    }

    void run() {
        LevelFilesLoader filesLoader = new LevelFilesLoader(ROOT, "roomPlanner", 4);

        int startSublevel = 0;
        int endSublevel = 5;

        for (int sublevel = startSublevel; sublevel <= endSublevel; sublevel++) {
            runSublevel(sublevel, filesLoader);
        }
    }

    private void runSublevel(int sublevel, LevelFilesLoader filesLoader) {
        SublevelFiles sublevelFiles = filesLoader.loadSublevel(sublevel);

        Parser parser = new Parser(sublevelFiles.inputLines());
        Context context = parser.parse();
        Level4 level4 = new Level4(context, sublevelFiles);
        level4.run();

        System.out.println(sublevelFiles.inputLines().getInputLines().size());
        sublevelFiles.close();
    }
}

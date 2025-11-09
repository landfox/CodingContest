package org.example;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class InputLines {
    private final List<String> inputLines;
    private final Iterator<String> lines;

    public InputLines(List<String> inputLines) {
        this.inputLines = inputLines;
        this.lines = inputLines.iterator();
    }

    public List<String> getInputLines() {
        return inputLines;
    }

    public String nextLine() {
        return lines.next();
    }

    public int nextInt() {
        return Integer.parseInt(lines.next());
    }

    public long nextLong() {
        return Long.parseLong(lines.next());
    }

    public float nextFloat() {
        return Float.parseFloat(lines.next());
    }

    public double nextDouble() {
        return Double.parseDouble(lines.next());
    }

    public List<String> nextStrings() {
        return nextStrings(" ", 0);
    }

    public List<String> nextStrings(String regex, int limit) {
        return Arrays.stream(lines.next().split(regex, limit))
                .toList();
    }

    public List<Integer> nextInts() {
        return nextInts(" ", 0);
    }

    public List<Integer> nextInts(String regex, int limit) {
        return Arrays.stream(lines.next().split(regex, limit))
                .map(Integer::parseInt)
                .toList();
    }

    public List<Long> nextLongs() {
        return nextLongs(" ", 0);
    }

    public List<Long> nextLongs(String regex, int limit) {
        return Arrays.stream(lines.next().split(regex, limit))
                .map(Long::parseLong)
                .toList();
    }

    public List<Float> nextFloats() {
        return nextFloats(" ", 0);
    }

    public List<Float> nextFloats(String regex, int limit) {
        return Arrays.stream(lines.next().split(regex, limit))
                .map(Float::parseFloat)
                .toList();
    }

    public List<Double> nextDoubles() {
        return nextDoubles(" ", 0);
    }

    public List<Double> nextDoubles(String regex, int limit) {
        return Arrays.stream(lines.next().split(regex, limit))
                .map(Double::parseDouble)
                .toList();
    }
}

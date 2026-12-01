package aoc2026;

import misc.FileReader;
import misc.Helper;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Day01 {
    public static void main(String[] args) throws IOException {
        System.out.printf("Solution 1: %d\n", problem1("resources/2026/2026_01.txt"));
        System.out.printf("Solution 2: %d\n", problem2("resources/2026/2026_01.txt"));
    }

    public static long problem1(String filename) throws IOException {
        List<Integer> input = FileReader.getInputAsIntegerList(filename);
        Map<Integer, Long> map = Helper.generateIntegerMapFromList(input);

        return map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).limit(3).mapToLong(Map.Entry::getKey).reduce(1, (a, b) -> a * b);
    }

    public static long problem2(String filename) throws IOException {
        List<Integer> input = FileReader.getInputAsIntegerList(filename);
        Map<Integer, Long> map = Helper.generateIntegerMapFromList(input);

        return map.entrySet().stream().sorted(Map.Entry.comparingByValue()).limit(3).mapToLong(Map.Entry::getKey).reduce(1, (a, b) -> a * b);
    }
}

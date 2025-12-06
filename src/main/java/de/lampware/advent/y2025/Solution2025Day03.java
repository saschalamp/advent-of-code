package de.lampware.advent.y2025;

import de.lampware.advent.TestDataReader;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Solution2025Day03 {

    static void main(String[] args) {
        try (TestDataReader reader = TestDataReader.getReader("y2025/day03")) {
            var ranges = reader.readLines();

            Solution2025Day03 solver = new Solution2025Day03();

            var solution1 = solver.solve1(ranges);
            System.out.println("Solution 1: " + solution1);

            var solution2 = solver.solve2(ranges);
            System.out.println("Solution 2: " + solution2);
        }
    }

    int solve1(List<String> input) {
        return input.stream()
                .mapToInt(this::getLargestJoltage1)
                .sum();
    }

    private int getLargestJoltage1(String input) {
        var first = 0;
        var second = 0;
        for (int i = 0; i < input.length(); i++) {
            var c = Character.getNumericValue(input.charAt(i));
            if (c > first && i < input.length() - 1) {
                first = c;
                second = 0;
            } else if (c > second) {
                second = c;
            }
        }
        return first * 10 + second;
    }

    long solve2(List<String> input) {
        return input.stream()
                .mapToLong(this::getLargestJoltage2)
                .sum();
    }

    private long getLargestJoltage2(String input) {
        var chars = input.chars().map(Character::getNumericValue).boxed().toList();
        var positions = IntStream.range(chars.size() - 12, chars.size()).boxed().collect(Collectors.toCollection(ArrayList::new));
        var previousPosition = -1;
        for (int i = 0; i < 12; i++) {
            var currentPosition = positions.get(i);
            var maxPosition = currentPosition;
            var max = chars.get(currentPosition);
            while (currentPosition > previousPosition) {
                if (chars.get(currentPosition) >= max) {
                    max = chars.get(currentPosition);
                    maxPosition = currentPosition;
                }
                currentPosition -= 1;
            }
            previousPosition = maxPosition;
            positions.set(i, maxPosition);
        }
        return positions.stream().mapToLong(chars::get).reduce(0, (a, b) -> a * 10 + b);
    }
}

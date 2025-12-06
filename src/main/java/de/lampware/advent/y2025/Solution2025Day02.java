package de.lampware.advent.y2025;

import de.lampware.advent.TestDataReader;

import java.util.List;
import java.util.stream.IntStream;

public class Solution2025Day02 {

    static void main(String[] args) {
        try (TestDataReader reader = TestDataReader.getReader("y2025/day02")) {
            var ranges = List.of(reader.readLines().getFirst().split(","));

            Solution2025Day02 solver = new Solution2025Day02();

            var solution1 = solver.solve1(ranges);
            System.out.println("Solution 1: " + solution1);

            var solution2 = solver.solve2(ranges);
            System.out.println("Solution 2: " + solution2);
        }
    }

    long solve1(List<String> input) {
        return solve(input, true);
    }

    long solve2(List<String> input) {
        return solve(input, false);
    }

    private long solve(List<String> input, boolean twiceOnly) {
        return input.stream()
                .map(s -> s.split("-"))
                .mapToLong(r -> solveSingularRange(r[0], r[1], twiceOnly))
                .sum();
    }

    private long solveSingularRange(String low, String high, boolean twiceOnly) {
        var total = 0L;
        var current = Long.parseLong(low);
        var highAsInt = Long.parseLong(high);
        while (current <= highAsInt) {
            var currentStr = Long.toString(current);
            if (isInvalidRange(currentStr, twiceOnly)) {
                total += current;
            }
            current += 1;
        }

        return total;
    }

    private boolean isInvalidRange(String number, boolean twiceOnly) {
        if (twiceOnly) {
            return isRepeatingNumber(number, 2);
        }
        return IntStream.range(2, number.length() + 1)
                .anyMatch(r -> isRepeatingNumber(number, r));
    }

    private boolean isRepeatingNumber(String number, int repetitions) {
        if (number.length() % repetitions != 0) {
            return false;
        }
        var offset = number.length() / repetitions;
        for (int i = 0; i < number.length() - offset; i += offset) {
            var first = number.substring(i, i + offset);
            var second = number.substring(i + offset, i + 2 * offset);

            if (!first.equals(second)) {
                return false;
            }
        }
        return true;
    }
}

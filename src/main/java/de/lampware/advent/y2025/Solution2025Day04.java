package de.lampware.advent.y2025;

import de.lampware.advent.TestDataReader;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Solution2025Day04 {

    static void main(String[] args) {
        try (TestDataReader reader = TestDataReader.getReader("y2025/day04")) {
            var ranges = reader.readLines();
            var shelf = Shelf.create(ranges);

            Solution2025Day04 solver = new Solution2025Day04();

            var solution1 = solver.solve1(shelf);
            System.out.println("Solution 1: " + solution1);
        }

        try (TestDataReader reader = TestDataReader.getReader("y2025/day04")) {
            var ranges = reader.readLines();
            var shelf = Shelf.create(ranges);

            Solution2025Day04 solver = new Solution2025Day04();

            var solution2 = solver.solve2(shelf);
            System.out.println("Solution 2: " + solution2);
        }
    }

    long solve1(Shelf shelf) {
        return shelf.removeAccessible();
    }

    long solve2(Shelf shelf) {
        var latest = 0L;
        var total = 0L;
        do {
            latest = shelf.removeAccessible();
            total += latest;
            shelf.cleanState();
        } while (latest > 0);
        return total;
    }

    static class Shelf {

        private final int[][] positions;

        Shelf(int[][] positions) {
            this.positions = positions;
        }

        static Shelf create(List<String> input) {
            var positions = new int[input.size()][];
            for (int i = 0; i < input.size(); i++) {
                positions[i] = input.get(i).chars()
                        .toArray();
            }
            return new Shelf(positions);
        }

        long removeAccessible() {
            return IntStream.range(0, this.positions.length)
                    .flatMap(i -> IntStream.range(0, this.positions[i].length)
                            .filter(j -> this.removeIfPossible(i, j)))
                    .count();
        }

        void cleanState() {
            for (int i = 0; i < this.positions.length; i++) {
                for (int j = 0; j < this.positions[i].length; j++) {
                    if (this.positions[i][j] == 'x') {
                        this.positions[i][j] = '.';
                    }
                }
            }
        }

        boolean removeIfPossible(int x, int y) {
            if (positions[x][y] == '@' && countNeighbours(x, y) < 4) {
                positions[x][y] = 'x';
                return true;
            }
            return false;
        }

        int countNeighbours(int x, int y) {
            var count = 0;
            for (int i = Math.max(x - 1, 0); i < Math.min(x + 2, this.positions.length); i++) {
                for (int j = Math.max(y - 1, 0); j < Math.min(y + 2, this.positions[i].length); j++) {
                    if (positions[i][j] != '.' && !(i == x && j == y)) {
                        count++;
                    }
                }
            }
            return count;
        }
    }
}

package de.lampware.advent.y2025;

import de.lampware.advent.TestDataReader;

import java.util.List;

public class Solution2025Day01 {

    static void main(String[] args) {
        try (TestDataReader reader = TestDataReader.getReader("y2025/day01")) {
            var lines = reader.readLines();

            Solution2025Day01 solver = new Solution2025Day01();

            int solution1 = solver.solve1(lines);
            System.out.println("Solution 1: " + solution1);

            int solution2 = solver.solve2(lines);
            System.out.println("Solution 2: " + solution2);
        }
    }

    int solve1(List<String> input) {
        if (input.isEmpty()) {
            return 0;
        }

        Safe safe = new Safe();
        for (String rotation : input) {
            safe.move(rotation);
        }
        return safe.currentCode;
    }

    int solve2(List<String> input) {
        if (input.isEmpty()) {
            return 0;
        }

        Safe safe = new Safe(true);
        for (String rotation : input) {
            safe.move(rotation);
        }
        return safe.currentCode;
    }

    private static class Safe {

        private static final int STARTING_POSITION = 50;
        private static final int TOTAL_ROTATIONS = 100;

        private final boolean countOnPassingZero;
        private int currentPosition = STARTING_POSITION;
        private int currentCode = 0;

        public Safe() {
            this.countOnPassingZero = false;
        }

        public Safe(boolean countOnPassingZero) {
            this.countOnPassingZero = countOnPassingZero;
        }

        public void move(String rotation) {
            int factor = rotation.startsWith("L") ? -1 : 1;
            int absoluteSteps = Integer.parseInt(rotation.substring(1));
            int normalizedSteps = (factor * absoluteSteps) % TOTAL_ROTATIONS;
            int originalPosition = this.currentPosition;
            this.currentPosition = (this.currentPosition + normalizedSteps);

            if (this.countOnPassingZero) {
                this.currentCode += absoluteSteps / TOTAL_ROTATIONS;
                if (originalPosition != 0 && (this.currentPosition < 0 || this.currentPosition > TOTAL_ROTATIONS)) {
                    this.currentCode += 1;
                }
            }
            this.currentPosition = Math.floorMod(this.currentPosition, TOTAL_ROTATIONS);


            if (this.currentPosition == 0) {
                this.currentCode += 1;
            }

//            System.out.printf("Rotate: %s, Start: %d, Stop: %d, Code: %d\n",
//                    rotation, originalPosition, this.currentPosition, this.currentCode);
        }
    }
}

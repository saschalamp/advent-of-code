package de.lampware.advent.y2025;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class Solution2025Day04Test {

    private final Solution2025Day04 solver = new Solution2025Day04();

    @ParameterizedTest
    @MethodSource("testCountNeighboursProvider")
    void testCountNeighbours(int[][] positions, int x, int y, int expected) {
        var shelf = new Solution2025Day04.Shelf(positions);
        assertThat(shelf.countNeighbours(x, y)).isEqualTo(expected);
    }

    private static Stream<Arguments> testCountNeighboursProvider() {
        return Stream.of(
                Arguments.of(
                        new int[][]{
                                {'@'},
                        },
                        0, 0, 0),
                Arguments.of(
                        new int[][]{
                                {'.', '@', '.'},
                        },
                        0, 1, 0),
                Arguments.of(
                        new int[][]{
                                {'@', '@', '@'},
                        },
                        0, 1, 2),
                Arguments.of(
                        new int[][]{
                                {'@', '@', '@'},
                                {'@', '@', '@'},
                                {'@', '@', '@'},
                        },
                        1, 1, 8)
        );
    }

    @ParameterizedTest
    @MethodSource("testSolve1Provider")
    void testSolve1(int[][] positions, int expected) {
        var shelf = new Solution2025Day04.Shelf(positions);
        assertThat(solver.solve1(shelf)).isEqualTo(expected);
    }

    private static Stream<Arguments> testSolve1Provider() {
        return Stream.of(
                Arguments.of(
                        new int[][]{
                                {'.', '.', '@', '@', '.', '@', '@', '@', '@', '.',},
                                {'@', '@', '@', '.', '@', '.', '@', '.', '@', '@',},
                                {'@', '@', '@', '@', '@', '.', '@', '.', '@', '@',},
                                {'@', '.', '@', '@', '@', '@', '.', '.', '@', '.',},
                                {'@', '@', '.', '@', '@', '@', '@', '.', '@', '@',},
                                {'.', '@', '@', '@', '@', '@', '@', '@', '.', '@',},
                                {'.', '@', '.', '@', '.', '@', '.', '@', '@', '@',},
                                {'@', '.', '@', '@', '@', '.', '@', '@', '@', '@',},
                                {'.', '@', '@', '@', '@', '@', '@', '@', '@', '.',},
                                {'@', '.', '@', '.', '@', '@', '@', '.', '@', '.',},
                        },
                        13)
        );
    }

    @ParameterizedTest
    @MethodSource("testSolve2Provider")
    void testSolve2(int[][] positions, int expected) {
        var shelf = new Solution2025Day04.Shelf(positions);
        assertThat(solver.solve2(shelf)).isEqualTo(expected);
    }

    private static Stream<Arguments> testSolve2Provider() {
        return Stream.of(
                Arguments.of(
                        new int[][]{
                                {'.', '.', '@', '@', '.', '@', '@', '@', '@', '.',},
                                {'@', '@', '@', '.', '@', '.', '@', '.', '@', '@',},
                                {'@', '@', '@', '@', '@', '.', '@', '.', '@', '@',},
                                {'@', '.', '@', '@', '@', '@', '.', '.', '@', '.',},
                                {'@', '@', '.', '@', '@', '@', '@', '.', '@', '@',},
                                {'.', '@', '@', '@', '@', '@', '@', '@', '.', '@',},
                                {'.', '@', '.', '@', '.', '@', '.', '@', '@', '@',},
                                {'@', '.', '@', '@', '@', '.', '@', '@', '@', '@',},
                                {'.', '@', '@', '@', '@', '@', '@', '@', '@', '.',},
                                {'@', '.', '@', '.', '@', '@', '@', '.', '@', '.',},
                        },
                        43)
        );
    }
}
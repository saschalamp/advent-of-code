package de.lampware.advent.y2025;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class Solution2025Day01Test {

    private final Solution2025Day01 solver = new Solution2025Day01();

    @Test
    void testSolve1_trivial() {
        assertThat(solver.solve1(List.of())).isEqualTo(0);
    }

    @Test
    void testSolve1_turnRightOnce_hitting0() {
        assertThat(solver.solve1(List.of("R50"))).isEqualTo(1);
    }

    @Test
    void testSolve1_turnRightOnce_notHitting0() {
        assertThat(solver.solve1(List.of("R1"))).isEqualTo(0);
    }

    @Test
    void testSolve1_turnRightTwice_hitting0() {
        assertThat(solver.solve1(List.of("R40", "R10"))).isEqualTo(1);
    }

    @Test
    void testSolve1_turnRightThenLeft_hitting0() {
        assertThat(solver.solve1(List.of("R60", "L10"))).isEqualTo(1);
    }

    @Test
    void testSolve1_turnRightOnce_hitting0_thenMovingAway() {
        assertThat(solver.solve1(List.of("R50", "R50"))).isEqualTo(1);
    }

    @Test
    void testSolve1_turnRightOnce_hitting0_thenMovingAway_thenHitting0Again() {
        assertThat(solver.solve1(List.of("R50", "R40", "L40"))).isEqualTo(2);
    }

    @Test
    void testSolve1_turnRightOnce_hitting0_thenMovingAway_thenHitting0Again_thenMovingAway() {
        assertThat(solver.solve1(List.of("R50", "R40", "L40", "R50"))).isEqualTo(2);
    }

    @Test
    void testSolve1_exampleCase() {
        assertThat(solver.solve1(List.of(
                "L68",
                "L30",
                "R48",
                "L5",
                "R60",
                "L55",
                "L1",
                "L99",
                "R14",
                "L82"
        ))).isEqualTo(3);
    }

    @Test
    void testSolve2_trivial() {
        assertThat(solver.solve2(List.of())).isEqualTo(0);
    }

    @Test
    void testSolve2_turnRightOnce_hitting0() {
        assertThat(solver.solve2(List.of("R50"))).isEqualTo(1);
    }

    @Test
    void testSolve2_turnRightOnce_notHitting0() {
        assertThat(solver.solve2(List.of("R1"))).isEqualTo(0);
    }

    @Test
    void testSolve2_turnRightOnce_passing0() {
        assertThat(solver.solve2(List.of("R60"))).isEqualTo(1);
    }

    @Test
    void testSolve2_turnRightOnce_passing0Twice() {
        assertThat(solver.solve2(List.of("R160"))).isEqualTo(2);
    }

    @Test
    void testSolve2_turnRightOnce_passing0Twice_thenHitting0() {
        assertThat(solver.solve2(List.of("R250"))).isEqualTo(3);
    }

    @Test
    void testSolve2_turnRightOnce_passing0Thrice() {
        assertThat(solver.solve2(List.of("R260"))).isEqualTo(3);
    }

    @Test
    void testSolve2_turnRightTwice_hitting0() {
        assertThat(solver.solve2(List.of("R40", "R10"))).isEqualTo(1);
    }

    @Test
    void testSolve2_turnRightThenLeft_hitting0() {
        assertThat(solver.solve2(List.of("R60", "L10"))).isEqualTo(2);
    }

    @Test
    void testSolve2_turnLefttThenRightt_hitting0() {
        assertThat(solver.solve2(List.of("L60", "R10"))).isEqualTo(2);
    }

    @Test
    void testSolve2_turnRightOnce_hitting0_thenMovingAway() {
        assertThat(solver.solve2(List.of("R50", "R50"))).isEqualTo(1);
    }

    @Test
    void testSolve2_turnRightOnce_hitting0_thenMovingLeft() {
        assertThat(solver.solve2(List.of("R50", "L50"))).isEqualTo(1);
    }

    @Test
    void testSolve2_turnRightOnce_hitting0_thenMovingAway_thenHitting0Again() {
        assertThat(solver.solve2(List.of("R50", "R40", "L40"))).isEqualTo(2);
    }

    @Test
    void testSolve2_turnRightOnce_hitting0_thenMovingAway_thenHitting0Again_thenMovingAway() {
        assertThat(solver.solve2(List.of("R50", "R40", "L40", "R50"))).isEqualTo(2);
    }

    @Test
    void testSolve2_try1() {
        assertThat(solver.solve2(List.of("R450"))).isEqualTo(5);
    }

    @Test
    void testSolve2_try2() {
        assertThat(solver.solve2(List.of("L450"))).isEqualTo(5);
    }

    @Test
    void testSolve2_exampleCase() {
        assertThat(solver.solve2(List.of(
                "L68",
                "L30",
                "R48",
                "L5",
                "R60",
                "L55",
                "L1",
                "L99",
                "R14",
                "L82"
        ))).isEqualTo(6);
    }
}
package de.lampware.advent.y2025;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class Solution2025Day02Test {

    private final Solution2025Day02 solver = new Solution2025Day02();

    @Test
    void testSolve1_trivial() {
        assertThat(solver.solve1(List.of("1-1"))).isEqualTo(0);
    }

    @Test
    void testSolve1_11Only() {
        assertThat(solver.solve1(List.of("11-11"))).isEqualTo(11);
    }

    @Test
    void testSolve1_22Only() {
        assertThat(solver.solve1(List.of("22-22"))).isEqualTo(22);
    }

    @Test
    void testSolve1_12Only() {
        assertThat(solver.solve1(List.of("12-12"))).isEqualTo(0);
    }

    @Test
    void testSolve1_222Only() {
        assertThat(solver.solve1(List.of("222-222"))).isEqualTo(0);
    }

    @Test
    void testSolve1_threeDigitRange() {
        assertThat(solver.solve1(List.of("100-999"))).isEqualTo(0);
    }

    @Test
    void testSolve1_twoDigitRange() {
        assertThat(solver.solve1(List.of("10-99"))).isEqualTo(495);
    }

    @Test
    void testSolve1_twoDigitRange_and_fourDigitRange() {
        assertThat(solver.solve1(List.of("10-99", "1000-1999"))).isEqualTo(15140);
    }

    @Test
    void testSolve1_case1() {
        assertThat(solver.solve1(List.of("11-22"))).isEqualTo(33);
    }

    @Test
    void testSolve1_case2() {
        assertThat(solver.solve1(List.of(
                "11-22",
                "95-115",
                "998-1012",
                "1188511880-1188511890",
                "222220-222224",
                "1698522-1698528",
                "446443-446449",
                "38593856-38593862",
                "565653-565659",
                "824824821-824824827",
                "2121212118-2121212124"
        ))).isEqualTo(1227775554);
    }

    @Test
    void testSolve2_trivial() {
        assertThat(solver.solve2(List.of("1-1"))).isEqualTo(0);
    }

    @Test
    void testSolve2_11Only() {
        assertThat(solver.solve2(List.of("11-11"))).isEqualTo(11);
    }

    @Test
    void testSolve2_22Only() {
        assertThat(solver.solve2(List.of("22-22"))).isEqualTo(22);
    }

    @Test
    void testSolve2_12Only() {
        assertThat(solver.solve2(List.of("12-12"))).isEqualTo(0);
    }

    @Test
    void testSolve2_222Only() {
        assertThat(solver.solve2(List.of("222-222"))).isEqualTo(222);
    }

    @Test
    void testSolve2_threeDigitRange() {
        assertThat(solver.solve2(List.of("100-999"))).isEqualTo(4995L);
    }

    @Test
    void testSolve2_twoDigitRange() {
        assertThat(solver.solve2(List.of("10-99"))).isEqualTo(495);
    }

    @Test
    void testSolve2_twoDigitRange_and_fourDigitRange() {
        assertThat(solver.solve2(List.of("10-99", "1000-1999"))).isEqualTo(15140);
    }

    @Test
    void testSolve2_case1() {
        assertThat(solver.solve2(List.of("11-22"))).isEqualTo(33);
    }

    @Test
    void testSolve2_case2() {
        assertThat(solver.solve2(List.of(
                "11-22",
                "95-115",
                "998-1012",
                "1188511880-1188511890",
                "222220-222224",
                "1698522-1698528",
                "446443-446449",
                "38593856-38593862",
                "565653-565659",
                "824824821-824824827",
                "2121212118-2121212124"
        ))).isEqualTo(4174379265L);
    }
}
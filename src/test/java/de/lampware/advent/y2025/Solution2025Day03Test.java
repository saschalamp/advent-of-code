package de.lampware.advent.y2025;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class Solution2025Day03Test {

    private final Solution2025Day03 solver = new Solution2025Day03();

    @Test
    void testSolve1_ones() {
        assertThat(solver.solve1(List.of("111111"))).isEqualTo(11);
    }

    @Test
    void testSolve1_twos() {
        assertThat(solver.solve1(List.of("222222"))).isEqualTo(22);
    }

    @Test
    void testSolve1_21AndSomething() {
        assertThat(solver.solve1(List.of("20001"))).isEqualTo(21);
    }

    @Test
    void testSolve1_case1() {
        assertThat(solver.solve1(List.of("987654321111111"))).isEqualTo(98);
    }

    @Test
    void testSolve1_case2() {
        assertThat(solver.solve1(List.of("811111111111119"))).isEqualTo(89);
    }

    @Test
    void testSolve1_case3() {
        assertThat(solver.solve1(List.of("234234234234278"))).isEqualTo(78);
    }

    @Test
    void testSolve1_case4() {
        assertThat(solver.solve1(List.of("818181911112111"))).isEqualTo(92);
    }

    @Test
    void testSolve1_example() {
        assertThat(solver.solve1(List.of(
                "987654321111111",
                "811111111111119",
                "234234234234278",
                "818181911112111"
        ))).isEqualTo(357);
    }

    @Test
    void testSolve2_12Ones() {
        assertThat(solver.solve2(List.of("111111111111"))).isEqualTo(111111111111L);
    }

    @Test
    void testSolve2_12OnesBut1() {
        assertThat(solver.solve2(List.of("1111111111111"))).isEqualTo(111111111111L);
    }

    @Test
    void testSolve2_98765432198143() {
        assertThat(solver.solve2(List.of("98765432198143"))).isEqualTo(987654398143L);
    }

    @Test
    void testSolve2_987654321111111() {
        assertThat(solver.solve2(List.of("987654321111111"))).isEqualTo(987654321111L);
    }

    @Test
    void testSolve2_811111111111119() {
        assertThat(solver.solve2(List.of("811111111111119"))).isEqualTo(811111111119L);
    }

    @Test
    void testSolve2_234234234234278() {
        assertThat(solver.solve2(List.of("234234234234278"))).isEqualTo(434234234278L);
    }

    @Test
    void testSolve2_example() {
        assertThat(solver.solve2(List.of(
                "987654321111111",
                "811111111111119",
                "234234234234278",
                "818181911112111"
        ))).isEqualTo(3121910778619L);
    }
}
package io.github.tejasgta.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class TwoSumTest {

    private final TwoSum solution = new TwoSum();

    @Test
    void findsPairInMiddle() {
        assertArrayEquals(new int[] {0, 1}, solution.twoSum(new int[] {2, 7, 11, 15}, 9));
    }

    @Test
    void pairCanBeAdjacent() {
        assertArrayEquals(new int[] {0, 1}, solution.twoSum(new int[] {3, 3}, 6));
    }

    @Test
    void returnsEmptyWhenNoPair() {
        assertArrayEquals(new int[0], solution.twoSum(new int[] {1, 2, 3}, 10));
    }
}

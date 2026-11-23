package dev.drf.leetcode.minimum.moves.to.equal.array.elements.iii;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MinimumMovesToEqualArrayElementsIIIProblemTest {
    private final MinimumMovesToEqualArrayElementsIIIProblem problem = new MinimumMovesToEqualArrayElementsIIIProblem();

    @Test
    void example1() {
        // Input: nums = [2,1,3]
        // Output: 3
        int[] nums = {2, 1, 3};

        int out = problem.minMoves(nums);

        assertEquals(3, out);
    }

    @Test
    void example2() {
        // Input: nums = [4,4,5]
        // Output: 2
        int[] nums = {4, 4, 5};

        int out = problem.minMoves(nums);

        assertEquals(2, out);
    }
}

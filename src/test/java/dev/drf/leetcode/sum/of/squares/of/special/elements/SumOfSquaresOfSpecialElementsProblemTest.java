package dev.drf.leetcode.sum.of.squares.of.special.elements;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SumOfSquaresOfSpecialElementsProblemTest {
    private final SumOfSquaresOfSpecialElementsProblem problem = new SumOfSquaresOfSpecialElementsProblem();

    @Test
    void example1() {
        // Input: nums = [1,2,3,4]
        // Output: 21
        int[] nums = {1, 2, 3, 4};

        int out = problem.sumOfSquares(nums);

        assertEquals(21, out);
    }

    @Test
    void example2() {
        // Input: nums = [2,7,1,19,18,3]
        // Output: 63
        int[] nums = {2, 7, 1, 19, 18, 3};

        int out = problem.sumOfSquares(nums);

        assertEquals(63, out);
    }
}

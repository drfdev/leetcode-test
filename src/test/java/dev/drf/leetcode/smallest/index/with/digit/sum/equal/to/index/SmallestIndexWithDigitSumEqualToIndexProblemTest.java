package dev.drf.leetcode.smallest.index.with.digit.sum.equal.to.index;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SmallestIndexWithDigitSumEqualToIndexProblemTest {
    private final SmallestIndexWithDigitSumEqualToIndexProblem problem = new SmallestIndexWithDigitSumEqualToIndexProblem();

    @Test
    void example1() {
        // Input: nums = [1,3,2]
        // Output: 2
        int[] nums = {1, 3, 2};

        int out = problem.smallestIndex(nums);

        assertEquals(2, out);
    }

    @Test
    void example2() {
        // Input: nums = [1,10,11]
        // Output: 1
        int[] nums = {1, 10, 11};

        int out = problem.smallestIndex(nums);

        assertEquals(1, out);
    }

    @Test
    void example3() {
        // Input: nums = [1,2,3]
        // Output: -1
        int[] nums = {1, 2, 3};

        int out = problem.smallestIndex(nums);

        assertEquals(-1, out);
    }
}

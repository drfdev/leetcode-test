package dev.drf.leetcode.subarrays.distinct.element.sum.of.squares.i;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubarraysDistinctElementSumOfSquaresIProblemTest {
    private final SubarraysDistinctElementSumOfSquaresIProblem problem = new SubarraysDistinctElementSumOfSquaresIProblem();

    @Test
    void example1() {
        // Input: nums = [1,2,1]
        // Output: 15
        List<Integer> nums = List.of(1, 2, 1);

        int value = problem.sumCounts(nums);

        assertEquals(15, value);
    }

    @Test
    void example2() {
        // Input: nums = [1,1]
        // Output: 3
        List<Integer> nums = List.of(1, 1);

        int value = problem.sumCounts(nums);

        assertEquals(3, value);
    }
}

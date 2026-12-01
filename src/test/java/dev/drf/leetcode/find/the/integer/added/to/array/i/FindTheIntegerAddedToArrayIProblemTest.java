package dev.drf.leetcode.find.the.integer.added.to.array.i;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FindTheIntegerAddedToArrayIProblemTest {
    private final FindTheIntegerAddedToArrayIProblem problem = new FindTheIntegerAddedToArrayIProblem();

    @Test
    void example1() {
        // Input: nums1 = [2,6,4], nums2 = [9,7,5]
        // Output: 3
        int[] nums1 = {2, 6, 4};
        int[] nums2 = {9, 7, 5};

        int out = problem.addedInteger(nums1, nums2);

        assertEquals(3, out);
    }

    @Test
    void example2() {
        // Input: nums1 = [10], nums2 = [5]
        // Output: -5
        int[] nums1 = {10};
        int[] nums2 = {5};

        int out = problem.addedInteger(nums1, nums2);

        assertEquals(-5, out);
    }

    @Test
    void example3() {
        // Input: nums1 = [1,1,1,1], nums2 = [1,1,1,1]
        // Output: 0
        int[] nums1 = {1, 1, 1, 1};
        int[] nums2 = {1, 1, 1, 1};

        int out = problem.addedInteger(nums1, nums2);

        assertEquals(0, out);
    }
}

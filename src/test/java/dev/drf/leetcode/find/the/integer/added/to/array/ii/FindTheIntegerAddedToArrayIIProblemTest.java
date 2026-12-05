package dev.drf.leetcode.find.the.integer.added.to.array.ii;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FindTheIntegerAddedToArrayIIProblemTest {
    private final FindTheIntegerAddedToArrayIIProblem problem = new FindTheIntegerAddedToArrayIIProblem();

    @Test
    void example1() {
        // Input: nums1 = [4,20,16,12,8], nums2 = [14,18,10]
        // Output: -2
        int[] nums1 = {4, 20, 16, 12, 8};
        int[] nums2 = {14, 18, 10};

        int out = problem.minimumAddedInteger(nums1, nums2);

        assertEquals(-2, out);
    }

    @Test
    void example2() {
        // Input: nums1 = [3,5,5,3], nums2 = [7,7]
        // Output: 2
        int[] nums1 = {3, 5, 5, 3};
        int[] nums2 = {7, 7};

        int out = problem.minimumAddedInteger(nums1, nums2);

        assertEquals(2, out);
    }
}

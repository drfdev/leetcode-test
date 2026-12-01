package dev.drf.leetcode.find.the.integer.added.to.array.i;

import dev.drf.leetcode.Problem;

/**
 * https://leetcode.com/problems/find-the-integer-added-to-array-i/
 */
public class FindTheIntegerAddedToArrayIProblem implements Problem {
    public int addedInteger(int[] nums1, int[] nums2) {
        int min1 = nums1[0];
        int min2 = nums2[0];

        final int size = nums1.length;
        for (int i = 0; i < size; i++) {
            if (min1 < nums1[i]) {
                min1 = nums1[i];
            }
            if (min2 < nums2[i]) {
                min2 = nums2[i];
            }
        }

        return min2 - min1;
    }
}

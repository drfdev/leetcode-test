package dev.drf.leetcode.find.the.integer.added.to.array.ii;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/find-the-integer-added-to-array-ii/
 */
public class FindTheIntegerAddedToArrayIIProblem {
    public int minimumAddedInteger(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int diff1 = nums2[0] - nums1[0];
        int diff2 = nums2[0] - nums1[1];
        int diff3 = nums2[0] - nums1[2];

        int answer = Integer.MAX_VALUE;

        boolean correct1 = checkDiff(nums1, nums2, diff1);
        if (correct1) {
            answer = diff1;
        }

        boolean correct2 = checkDiff(nums1, nums2, diff2);
        if (correct2) {
            answer = Math.min(answer, diff2);
        }

        boolean correct3 = checkDiff(nums1, nums2, diff3);
        if (correct3) {
            answer = Math.min(answer, diff3);
        }

        return answer;
    }

    private boolean checkDiff(int[] nums1, int[] nums2, int diff) {
        final int size = nums1.length;
        final int sizeMinus2 = size - 2;
        int deleted = 0;
        int index2 = 0;
        for (int num1 : nums1) {
            int num2 = nums2[index2];
            int currentDiff = num2 - num1;

            if (currentDiff != diff) {
                deleted++;
            } else {
                index2++;
            }

            if (deleted > 2) {
                return false;
            }

            if (index2 == sizeMinus2) {
                return true;
            }
        }
        return false;
    }
}

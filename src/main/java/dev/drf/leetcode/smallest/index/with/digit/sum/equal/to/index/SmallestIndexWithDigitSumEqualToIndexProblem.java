package dev.drf.leetcode.smallest.index.with.digit.sum.equal.to.index;

import dev.drf.leetcode.Problem;

/**
 * https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/
 */
public class SmallestIndexWithDigitSumEqualToIndexProblem implements Problem {
    public int smallestIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int digitSum = digitSum(nums[i]);
            if (digitSum == i) {
                return i;
            }
        }

        return -1;
    }

    private int digitSum(int num) {
        if (num < 10) {
            return num;
        }
        // 0 <= nums[i] <= 1000
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num = num / 10;
        }
        return sum;
    }
}

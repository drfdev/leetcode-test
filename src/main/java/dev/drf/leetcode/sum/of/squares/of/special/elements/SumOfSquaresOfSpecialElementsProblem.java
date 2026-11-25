package dev.drf.leetcode.sum.of.squares.of.special.elements;

import dev.drf.leetcode.Problem;

/**
 * https://leetcode.com/problems/sum-of-squares-of-special-elements/
 */
public class SumOfSquaresOfSpecialElementsProblem implements Problem {
    public int sumOfSquares(int[] nums) {
        int totalSum = 0;
        int index = 1;
        final int n = nums.length;

        for (int num : nums) {
            if (n % index == 0) {
                totalSum += num * num;
            }
            index++;
        }

        return totalSum;
    }
}

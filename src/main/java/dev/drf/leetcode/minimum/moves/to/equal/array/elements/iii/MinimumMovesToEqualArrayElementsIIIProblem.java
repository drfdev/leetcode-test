package dev.drf.leetcode.minimum.moves.to.equal.array.elements.iii;

import dev.drf.leetcode.Problem;

/**
 * https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/
 */
public class MinimumMovesToEqualArrayElementsIIIProblem implements Problem {
    public int minMoves(int[] nums) {
        int max = nums[0];

        for (int num : nums) {
            max = Math.max(max, num);
        }

        int moveCount = 0;
        for (int num : nums) {
            moveCount += Math.abs(max - num);
        }

        return moveCount;
    }
}

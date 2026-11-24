package dev.drf.leetcode.subarrays.distinct.element.sum.of.squares.i;

import dev.drf.leetcode.Problem;

import java.util.HashSet;
import java.util.List;

/**
 * https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/
 */
public class SubarraysDistinctElementSumOfSquaresIProblem implements Problem {
    public int sumCounts(List<Integer> nums) {
        int totalSum = 0;

        var hashSet = new HashSet<Integer>();
        for (int i = 0; i < nums.size(); i++) {
            hashSet.clear();
            for (int j = i; j < nums.size(); j++) {
                hashSet.add(nums.get(j));
                final int size = hashSet.size();
                totalSum += size * size;
            }
        }

        return totalSum;
    }
}

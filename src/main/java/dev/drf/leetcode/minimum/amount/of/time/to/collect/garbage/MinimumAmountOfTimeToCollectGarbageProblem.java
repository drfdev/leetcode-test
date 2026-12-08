package dev.drf.leetcode.minimum.amount.of.time.to.collect.garbage;

import dev.drf.leetcode.Problem;

/**
 * https://leetcode.com/problems/minimum-amount-of-time-to-collect-garbage/
 */
public class MinimumAmountOfTimeToCollectGarbageProblem implements Problem {
    public int garbageCollection(String[] garbage, int[] travel) {
        final int houses = garbage.length;
        final int roads = houses - 1;

        final int[] path = new int[roads];

        path[0] = travel[0];
        for (int i = 1; i < roads; i++) {
            path[i] = travel[i] + path[i - 1];
        }

        int mIndex = -1;
        int pIndex = -1;
        int gIndex = -1;

        int result = 0;

        for (int i = 0; i < garbage.length; i++) {
            final var currentGarbage = garbage[i];
            if (currentGarbage.contains("M")) {
                mIndex = i;
            }
            if (currentGarbage.contains("P")) {
                pIndex = i;
            }
            if (currentGarbage.contains("G")) {
                gIndex = i;
            }
            result = result + currentGarbage.length();
        }

        if (mIndex > 0) {
            result = result + path[mIndex - 1];
        }
        if (pIndex > 0) {
            result = result + path[pIndex - 1];
        }
        if (gIndex > 0) {
            result = result + path[gIndex - 1];
        }

        return result;
    }
}

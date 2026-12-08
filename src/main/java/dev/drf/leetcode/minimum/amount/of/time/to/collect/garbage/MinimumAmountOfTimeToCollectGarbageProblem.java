package dev.drf.leetcode.minimum.amount.of.time.to.collect.garbage;

import dev.drf.leetcode.Problem;

/**
 * https://leetcode.com/problems/minimum-amount-of-time-to-collect-garbage/
 */
public class MinimumAmountOfTimeToCollectGarbageProblem implements Problem {
    public int garbageCollection(String[] garbage, int[] travel) {
        final int houses = garbage.length;
        final int roads = houses - 1;

        final int[] mSum = new int[houses];
        final int[] pSum = new int[houses];
        final int[] gSum = new int[houses];
        final int[] path = new int[roads];

        path[0] = travel[0];
        for (int i = 1; i < roads; i++) {
            path[i] = travel[i] + path[i - 1];
        }

        int mIndex = -1;
        int pIndex = -1;
        int gIndex = -1;

        for (int i = 0; i < garbage.length; i++) {
            final var chars = garbage[i].toCharArray();

            for (char ch : chars) {
                switch (ch) {
                    case 'M':
                        mSum[i]++;
                        mIndex = i;
                        break;
                    case 'P':
                        pSum[i]++;
                        pIndex = i;
                        break;
                    case 'G':
                        gSum[i]++;
                        gIndex = i;
                        break;
                }
            }

            if (i > 0) {
                mSum[i] = mSum[i] + mSum[i - 1];
                pSum[i] = pSum[i] + pSum[i - 1];
                gSum[i] = gSum[i] + gSum[i - 1];
            }
        }

        int result = 0;
        if (mIndex > -1) {
            result = result + mSum[mIndex];
            if (mIndex > 0) {
                result = result + path[mIndex - 1];
            }
        }
        if (pIndex > -1) {
            result = result + pSum[pIndex];
            if (pIndex > 0) {
                result = result + path[pIndex - 1];
            }
        }
        if (gIndex > -1) {
            result = result + gSum[gIndex];
            if (gIndex > 0) {
                result = result + path[gIndex - 1];
            }
        }

        return result;
    }
}

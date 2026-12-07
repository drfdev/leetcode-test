package dev.drf.leetcode.first.matching.character.from.both.ends;

import dev.drf.leetcode.Problem;

/**
 * https://leetcode.com/problems/first-matching-character-from-both-ends
 */
public class FirstMatchingCharacterFromBothEndsProblem implements Problem {
    public int firstMatchingIndex(String s) {
        final int n = s.length();
        int index = -1;

        final char[] chars = s.toCharArray();
        final int halfSize = n % 2 == 0
                ? n / 2
                : n / 2 + 1;
        for (int i = 0; i < halfSize; i++) {
            char left = chars[i];
            char right = chars[n - i - 1];
            if (left == right) {
                index = i;
                break;
            }
        }

        return index;
    }
}

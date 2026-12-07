package dev.drf.leetcode.first.matching.character.from.both.ends;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FirstMatchingCharacterFromBothEndsProblemTest {
    private final FirstMatchingCharacterFromBothEndsProblem problem = new FirstMatchingCharacterFromBothEndsProblem();

    @Test
    void example1() {
        // Input: s = "abcacbd"
        // Output: 1
        String s = "abcacbd";

        int out = problem.firstMatchingIndex(s);

        assertEquals(1, out);
    }

    @Test
    void example2() {
        // Input: s = "abc"
        // Output: 1
        String s = "abc";

        int out = problem.firstMatchingIndex(s);

        assertEquals(1, out);
    }

    @Test
    void example3() {
        // Input: s = "abcdab"
        // Output: -1
        String s = "abcdab";

        int out = problem.firstMatchingIndex(s);

        assertEquals(-1, out);
    }
}

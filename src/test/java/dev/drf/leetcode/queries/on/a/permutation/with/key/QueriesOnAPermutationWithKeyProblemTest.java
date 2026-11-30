package dev.drf.leetcode.queries.on.a.permutation.with.key;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class QueriesOnAPermutationWithKeyProblemTest {
    private final QueriesOnAPermutationWithKeyProblem problem = new QueriesOnAPermutationWithKeyProblem();

    @Test
    void example1() {
        // Input: queries = [3,1,2,1], m = 5
        // Output: [2,1,2,1]
        int[] queries = {3, 1, 2, 1};
        int m = 5;

        int[] answer = problem.processQueries(queries, m);

        int[] expected = {2, 1, 2, 1};
        assertArrayEquals(expected, answer);
    }

    @Test
    void example2() {
        // Input: queries = [4,1,2,2], m = 4
        // Output: [3,1,2,0]
        int[] queries = {4, 1, 2, 2};
        int m = 4;

        int[] answer = problem.processQueries(queries, m);

        int[] expected = {3, 1, 2, 0};
        assertArrayEquals(expected, answer);
    }

    @Test
    void example3() {
        // Input: queries = [7,5,5,8,3], m = 8
        // Output: [6,5,0,7,5]
        int[] queries = {7, 5, 5, 8, 3};
        int m = 8;

        int[] answer = problem.processQueries(queries, m);

        int[] expected = {6, 5, 0, 7, 5};
        assertArrayEquals(expected, answer);
    }
}

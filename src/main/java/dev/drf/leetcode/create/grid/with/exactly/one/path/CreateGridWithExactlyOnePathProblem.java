package dev.drf.leetcode.create.grid.with.exactly.one.path;

import dev.drf.leetcode.Problem;

/**
 * https://leetcode.com/problems/create-grid-with-exactly-one-path/
 */
public class CreateGridWithExactlyOnePathProblem implements Problem {
    public String[] createGrid(int m, int n) {
        String[] result = new String[m];

        final String first = ".".repeat(n);
        final String other = "#".repeat(n - 1) + ".";
        result[0] = first;
        for (int i = 1; i < m; i++) {
            result[i] = other;
        }

        return result;
    }
}

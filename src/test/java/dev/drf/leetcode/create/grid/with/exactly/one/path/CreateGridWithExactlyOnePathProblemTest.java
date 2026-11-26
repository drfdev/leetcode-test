package dev.drf.leetcode.create.grid.with.exactly.one.path;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class CreateGridWithExactlyOnePathProblemTest {
    private final CreateGridWithExactlyOnePathProblem problem = new CreateGridWithExactlyOnePathProblem();

    @Test
    void example1() {
        // Input: m = 2, n = 3
        // Output: ["..#","#.."]
        int m = 2, n = 3;

        var result = problem.createGrid(m, n);

        String[] expected = {"...", "##."};
        assertArrayEquals(expected, result);
    }

    @Test
    void example2() {
        // Input: m = 3, n = 3
        // Output: ["..#","#..","##."]
        int m = 3, n = 3;

        var result = problem.createGrid(m, n);

        String[] expected = {"...", "##.", "##."};
        assertArrayEquals(expected, result);
    }

    @Test
    void example3() {
        // Input: m = 1, n = 4
        // Output: ["...."]
        int m = 1, n = 4;

        var result = problem.createGrid(m, n);

        String[] expected = {"...."};
        assertArrayEquals(expected, result);
    }
}

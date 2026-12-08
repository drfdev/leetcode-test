package dev.drf.leetcode.minimum.amount.of.time.to.collect.garbage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MinimumAmountOfTimeToCollectGarbageProblemTest {
    private final MinimumAmountOfTimeToCollectGarbageProblem problem = new MinimumAmountOfTimeToCollectGarbageProblem();

    @Test
    void example1() {
        // Input: garbage = ["G","P","GP","GG"], travel = [2,4,3]
        // Output: 21
        String[] garbage = {"G", "P", "GP", "GG"};
        int[] travel = {2, 4, 3};

        int result = problem.garbageCollection(garbage, travel);

        assertEquals(21, result);
    }

    @Test
    void example2() {
        // Input: garbage = ["MMM","PGM","GP"], travel = [3,10]
        // Output: 37
        String[] garbage = {"MMM", "PGM", "GP"};
        int[] travel = {3, 10};

        int result = problem.garbageCollection(garbage, travel);

        assertEquals(37, result);
    }
}

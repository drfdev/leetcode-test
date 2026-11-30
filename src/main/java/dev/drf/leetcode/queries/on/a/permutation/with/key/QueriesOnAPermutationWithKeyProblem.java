package dev.drf.leetcode.queries.on.a.permutation.with.key;

import dev.drf.leetcode.Problem;

/**
 * https://leetcode.com/problems/queries-on-a-permutation-with-key/
 * Used solution:
 * https://leetcode.com/problems/queries-on-a-permutation-with-key/solutions/1148357/java1ms-om-lognm-solution-binary-indexed-qdb9/
 */
public class QueriesOnAPermutationWithKeyProblem implements Problem {
    public int[] processQueries(int[] queries, int m) {
        final int n = queries.length;
        int[] ans = new int[n];
        int[] indexes = new int[m + 1];

        FenwickTree biTree = new FenwickTree(n + m + 1);
        for (int i = 1; i <= m; i++) {
            indexes[i] = n + i;
            biTree.add(indexes[i], 1);
        }

        for (int i = 0; i < queries.length; i++) {
            int index = indexes[queries[i]];
            indexes[queries[i]] = n - i;
            ans[i] = biTree.sum(index - 1);
            biTree.add(index, -1);
            biTree.add(indexes[queries[i]], 1);
        }

        return ans;
    }

    /**
     * Binary Index Tree:
     * https://youtu.be/uSFzHCZ4E-8
     */
    private static class FenwickTree {
        private final int[] T;

        public FenwickTree(int capacity) {
            T = new int[capacity];
        }

        public int sum(int i) {
            int sum = 0;
            while (i > 0) {
                sum += T[i];
                i -= i & -i;
            }
            return sum;
        }

        public void add(int i, int k) {
            while (i < T.length) {
                T[i] += k;
                i += i & -i;
            }
        }
    }
}

class Solution {
    public int fib(int n) {
        // Store -1 as an "uncomputed" sentinel so 0 is still a valid cached result.
        int[] memo = new int[n + 1];
        java.util.Arrays.fill(memo, -1);
        return dfs(n, memo);
    }

    private int dfs(int n, int[] memo) {
        if (n <= 1) {
            return n; // Base cases: F(0) = 0, F(1) = 1
        }
        if (memo[n] != -1) {
            return memo[n]; // Reuse cached subproblem result
        }

        memo[n] = dfs(n - 1, memo) + dfs(n - 2, memo);
        return memo[n];
    }
}
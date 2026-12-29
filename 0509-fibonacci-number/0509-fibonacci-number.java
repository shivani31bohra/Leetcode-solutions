import java.util.Arrays;

class Solution {
    public int fib(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1); // -1 means not computed yet
        return solve(n, dp);
    }

    private int solve(int n, int[] dp) {
        if (n <= 1) return n; // Base cases: F(0) = 0, F(1) = 1
        if (dp[n] != -1) return dp[n]; // Reuse cached answer

        return dp[n] = solve(n - 1, dp) + solve(n - 2, dp);
    }
}
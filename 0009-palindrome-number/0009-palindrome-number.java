class Solution {
    public boolean isPalindrome(int x) {
        // Negative numbers and numbers ending in 0 (except 0 itself) cannot be palindromes.
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int revertedHalf = 0;

        // Build the reversed second half until it meets or exceeds the remaining front half.
        while (x > revertedHalf) {
            revertedHalf = revertedHalf * 10 + (x % 10);
            x /= 10;
        }

        // Even digits: x == revertedHalf (e.g., 1221 -> x=12, revertedHalf=12)
        // Odd digits:  x == revertedHalf / 10 (e.g., 121 -> x=1, revertedHalf=12)
        return x == revertedHalf || x == revertedHalf / 10;
    }
}
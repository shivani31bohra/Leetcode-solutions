class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0; // Empty array has no consecutive sequence
        }

        Set<Integer> seen = new HashSet<>(); // Capital 'S' for Set interface
        int longest = 1;

        for (int i = 0; i < n; i++) {
            seen.add(nums[i]); // Call add() on the 'seen' instance, not 'Set'
        }

        for (int current : seen) {
            if (!seen.contains(current - 1)) { // Use 'seen' instead of 'set'
                int correctNo = current;
                int length = 1;

                while (seen.contains(correctNo + 1)) {
                    length++;
                    correctNo++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }
}
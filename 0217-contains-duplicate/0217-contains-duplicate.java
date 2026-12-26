import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n = nums.length;
        Set<Integer> hashset = new HashSet<>();

        for (int i = 0; i < n; i++) {
            // add() returns false if the element is already in the set
            if (!hashset.add(nums[i])) {
                return true;
            }
        }

        // All elements were unique
        return false;
    }
}
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int cand1 = 0, cand2 = 0;
        int count1 = 0, count2 = 0;

        for (int num : nums) {
            if (num == cand1) {
                count1++;
            } else if (num == cand2) {
                count2++;
            } else if (count1 == 0) {
                cand1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                cand2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        int actual1 = 0, actual2 = 0;
        for (int num : nums) {
            if (num == cand1) {
                actual1++;
            } else if (num == cand2) {
                actual2++;
            }
        }

        int threshold = nums.length / 3;
        List<Integer> result = new ArrayList<>();
        if (actual1 > threshold) {
            result.add(cand1);
        }
        if (cand2 != cand1 && actual2 > threshold) {
            result.add(cand2);
        }

        return result;
    }
}
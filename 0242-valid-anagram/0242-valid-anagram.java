class Solution {
    public boolean isAnagram(String s, String t) {
        // Length alag ho toh anagram nahi ho sakta
        if (s.length() != t.length()) {
            return false;
        }

        // Frequency array for lowercase 'a' to 'z'
        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            // Increment for string s, decrement for string t
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        // Agar kisi bhi character ka net count 0 nahi hai, toh anagram nahi hai
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;
    }
}
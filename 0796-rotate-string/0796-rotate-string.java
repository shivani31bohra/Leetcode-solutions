class Solution {
    public boolean rotateString(String s, String goal) {
        // Lengths must match for valid rotations
        if (s.length() != goal.length()) {
            return false;
        }

        // Doubling s contains all possible rotations as substrings
        String doubled = s + s;
        return doubled.contains(goal);
    }
}
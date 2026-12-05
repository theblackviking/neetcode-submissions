class Solution {
    public boolean isAnagram(String s, String t) {

        // Check if both strings have equal lengths
        if (s.length() != t.length()) {
            return false;
        }

        // Create an array to count 26 letters
        int[] count = new int[26];

        // Count characters in both strings
        for (int i = 0; i < s.length(); i++) {

            count[s.charAt(i) - 'a']++;

            count[t.charAt(i) - 'a']--;
        }

        // Check if all character counts are zero
        for (int i = 0; i < 26; i++) {

            if (count[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
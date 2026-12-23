/*
 * Title: Valid Anagram
 * Platform: LeetCode #242
 * Difficulty: Easy
 * Status: Solved independently
 * Pattern: Arrays and Hashing
 * Approach:
 *   Check that both strings have equal length, then count character frequencies in an int[26] array.
 *   Increment for the first string, decrement for the second, and verify all counts end at zero.
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * Date Solved: 2026-12-21
 * Video Link:
 */

class Solution {

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
            counts[t.charAt(i) - 'a']--;
        }

        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.isAnagram("anagram", "nagaram"));
        System.out.println(sol.isAnagram("rat", "car"));
        System.out.println(sol.isAnagram("listen", "silent"));
    }
}

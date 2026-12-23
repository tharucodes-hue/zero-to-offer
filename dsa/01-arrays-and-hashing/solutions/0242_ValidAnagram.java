/*
 * Title: Valid Anagram
 * Platform: LeetCode #242
 * Difficulty: Easy
 * Status: Solved independently
 * Pattern: Arrays and Hashing
 * Date Solved: 2026-12-21
 * Video Link:
 *
 * Problem Summary (Own Words):
 *   Determine whether two strings contain the exact same characters with the exact same
 *   frequencies, regardless of character order.
 *
 * Brute Force Approach:
 *   Convert both strings to char arrays, sort them, and compare with Arrays.equals.
 *   Time: O(n log n), Space: O(n).
 *
 * Optimized Approach:
 *   After checking lengths match, use a fixed int[26] frequency balance array for lowercase
 *   English letters: increment for s, decrement for t, and verify every slot returns to zero.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) (fixed 26-element array)
 *
 * Edge Cases:
 *   - Strings of different lengths (immediate false)
 *   - Empty strings (valid anagram -> true)
 *   - Single-character mismatch or repeated characters ("aa", "a")
 *   - Follow-up: switch int[26] to HashMap<Character, Integer> for arbitrary Unicode input
 *
 * What I Learned:
 *   A fixed int[26] array avoids HashMap boxing overhead when the alphabet is bounded to a-z.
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

    private static void check(boolean actual, boolean expected, String label) {
        if (actual != expected) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        check(sol.isAnagram("anagram", "nagaram"), true, "standard anagram");
        check(sol.isAnagram("rat", "car"), false, "same length mismatch");
        check(sol.isAnagram("a", "ab"), false, "different lengths");
        check(sol.isAnagram("", ""), true, "empty strings");
        check(sol.isAnagram("listen", "silent"), true, "another anagram");

        System.out.println("All test cases passed.");
    }
}

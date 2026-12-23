/*
 * Title: Contains Duplicate
 * Platform: LeetCode #217
 * Difficulty: Easy
 * Status: Solved independently
 * Pattern: Arrays and Hashing
 * Date Solved: 2026-12-21
 * Video Link:
 *
 * Problem Summary (Own Words):
 *   Return true if any integer appears at least twice in the input array, or false if all
 *   elements are distinct.
 *
 * Brute Force Approach:
 *   Compare every pair (i, j) in O(n^2) time and O(1) space, or sort a copy first and check
 *   adjacent elements in O(n log n) time.
 *
 * Optimized Approach:
 *   Track seen elements in a HashSet while scanning once; HashSet.add() returns false as soon
 *   as a duplicate is encountered, enabling early exit.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * Edge Cases:
 *   - Empty array or single-element array (always false)
 *   - Negative integers and extreme int bounds (Integer.MIN_VALUE / Integer.MAX_VALUE)
 *   - All elements identical (returns true on index 1)
 *
 * What I Learned:
 *   Using HashSet.add() directly combines the membership check and insertion cleanly.
 */

import java.util.HashSet;
import java.util.Set;

class Solution {

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }

        return false;
    }

    private static void check(boolean actual, boolean expected, String label) {
        if (actual != expected) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        check(sol.containsDuplicate(new int[] {1, 2, 3, 1}), true, "basic duplicate");
        check(sol.containsDuplicate(new int[] {1, 2, 3, 4}), false, "all distinct");
        check(sol.containsDuplicate(new int[] {}), false, "empty array");
        check(sol.containsDuplicate(new int[] {42}), false, "single element");
        check(sol.containsDuplicate(new int[] {Integer.MIN_VALUE, 0, Integer.MIN_VALUE}), true, "negative min bound");

        System.out.println("All test cases passed.");
    }
}

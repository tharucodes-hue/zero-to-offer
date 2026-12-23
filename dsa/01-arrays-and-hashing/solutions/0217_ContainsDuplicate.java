/*
 * Title: Contains Duplicate
 * Platform: LeetCode #217
 * Difficulty: Easy
 * Status: Solved independently
 * Pattern: Arrays and Hashing
 * Approach:
 *   Insert each number into a HashSet as we iterate through the array.
 *   If add() returns false, the number has appeared before, so return true immediately.
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 * Date Solved: 2026-12-21
 * Video Link:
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

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.containsDuplicate(new int[] {1, 2, 3, 1}));
        System.out.println(sol.containsDuplicate(new int[] {1, 2, 3, 4}));
        System.out.println(sol.containsDuplicate(new int[] {1, 1, 1, 3, 3, 4, 3, 2, 4, 2}));
    }
}

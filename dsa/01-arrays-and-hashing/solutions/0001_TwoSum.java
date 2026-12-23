/*
 * Title: Two Sum
 * Platform: LeetCode #1
 * Difficulty: Easy
 * Status: Solved independently
 * Pattern: Arrays and Hashing
 * Date Solved: 2026-12-21
 * Video Link:
 *
 * Problem Summary (Own Words):
 *   Given an integer array and a target sum, return the indices of the two distinct
 *   elements that add up to the target.
 *
 * Brute Force Approach:
 *   Check every pair (i, j) with i < j using nested loops until nums[i] + nums[j] == target.
 *   Time: O(n^2), Space: O(1).
 *
 * Optimized Approach:
 *   Store each visited value -> index in a HashMap during a single pass.
 *   For each element, look up (target - nums[i]) in O(1) average time before inserting nums[i].
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * Edge Cases:
 *   - Duplicate values that sum to target (e.g., [3, 3] with target 6)
 *   - Negative numbers and zero (e.g., [-3, 4, 3, 90] with target 0)
 *   - Two-element minimum valid array
 *
 * What I Learned:
 *   Lookup before insertion prevents pairing an element with itself while still handling duplicates.
 */

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (indexByValue.containsKey(complement)) {
                return new int[] { indexByValue.get(complement), i };
            }
            indexByValue.put(nums[i], i);
        }

        throw new IllegalArgumentException("No two sum solution found");
    }

    private static void check(int[] actual, int[] expected, String label) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(
                    label + ": expected " + Arrays.toString(expected) + " but got " + Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        check(sol.twoSum(new int[] {2, 7, 11, 15}, 9), new int[] {0, 1}, "standard case");
        check(sol.twoSum(new int[] {3, 2, 4}, 6), new int[] {1, 2}, "unsorted case");
        check(sol.twoSum(new int[] {3, 3}, 6), new int[] {0, 1}, "duplicate values");
        check(sol.twoSum(new int[] {-3, 4, 3, 90}, 0), new int[] {0, 2}, "negatives summing to zero");

        System.out.println("All test cases passed.");
    }
}

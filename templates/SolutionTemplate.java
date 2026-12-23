/*
 * Title: Problem Title
 * Platform: LeetCode #0000
 * Difficulty: Easy
 * Status: Attempted
 *   (Valid statuses: Attempted | Solved independently | Re-solved after one week | Interview-ready)
 * Pattern: Pattern Name
 * Date Solved: YYYY-MM-DD
 * Video Link:
 *
 * Problem Summary (Own Words):
 *   Summarize the input, output, and goal in your own words (do not copy problem statements).
 *
 * Brute Force Approach:
 *   Describe the naive baseline and its time/space complexity (e.g., nested loops in O(n^2)).
 *
 * Optimized Approach:
 *   Explain the key insight or data structure that removes redundant work.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * Edge Cases:
 *   - Empty or single-element input
 *   - Duplicate values, negative numbers, or extreme bounds
 *
 * What I Learned:
 *   Key takeaway or common mistake to avoid next time.
 */

import java.util.*;

class Solution {

    // Replace with the problem's solution method
    public int solve(int[] nums) {
        return 0;
    }

    private static void check(int actual, int expected, String label) {
        if (actual != expected) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        // Standard and edge test cases
        check(sol.solve(new int[] {1, 2, 3}), 0, "basic case");
        check(sol.solve(new int[] {}), 0, "empty input");

        System.out.println("All test cases passed.");
    }
}

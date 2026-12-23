/*
 * Title: Two Sum
 * Platform: LeetCode #1
 * Difficulty: Easy
 * Status: Solved independently
 * Pattern: Arrays and Hashing
 * Approach:
 *   Scan the array once while storing each seen value and its index in a HashMap.
 *   For every element, check whether (target - current) is already in the map.
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 * Date Solved: 2026-12-21
 * Video Link:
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

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(Arrays.toString(sol.twoSum(new int[] {2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(sol.twoSum(new int[] {3, 2, 4}, 6)));
        System.out.println(Arrays.toString(sol.twoSum(new int[] {3, 3}, 6)));
    }
}

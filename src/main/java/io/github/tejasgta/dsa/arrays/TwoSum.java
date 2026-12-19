package io.github.tejasgta.dsa.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * 1. Two Sum — https://leetcode.com/problems/two-sum/
 *
 * <p>Approach: one-pass hash map. For each value, check whether its complement
 * ({@code target - value}) was already seen; if so we have the pair. Otherwise
 * store value → index and continue.
 *
 * <p>Time: O(n) · Space: O(n)
 */
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            Integer j = seen.get(complement);
            if (j != null) {
                return new int[] {j, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}

class Solution {
    private int atMost(int[] nums, int k) {
        int res = 0, l = 0, r = 0;
        Map<Integer, Integer> freq = new HashMap<>();

        while (r < nums.length) {
            freq.merge(nums[r], 1, Integer::sum);

            while (freq.size() > k) {
                freq.computeIfPresent(nums[l], (_, v) -> v == 1 ? null : v - 1);
                l++;
            }

            res += r - l + 1;
            r++;
        }

        return res;
    }

    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }
}

// https://leetcode.com/problems/subarrays-with-k-different-integers

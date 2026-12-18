class Solution {
    public int minimumDifference(int[] nums, int k) {
        int l = 0, r = 0;
        int res = Integer.MAX_VALUE;
        Arrays.sort(nums);

        while (r < nums.length) {
            if (r - l + 1 == k) {
                res = Math.min(res, nums[r] - nums[l]);
                l++;
            }            
            r++;
        }

        return res == Integer.MAX_VALUE ? 0 : res;
    }
}

// https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/

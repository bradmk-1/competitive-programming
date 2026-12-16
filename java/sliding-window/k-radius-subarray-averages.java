class Solution {
    public int[] getAverages(int[] nums, int k) {
        int l = 0, r = 0;
        long curr = 0;
        int[] res = new int[nums.length];
        int windowSize = (2 * k) + 1;
        Arrays.fill(res, -1);

        while (r < nums.length) {
            curr += nums[r];

            if (r - l + 1 == windowSize) {
                res[r - k] = (int) (curr / windowSize);
                curr -= nums[l];
                l++;
            }
            r++;
        }
        return res;
    }
}

// https://leetcode.com/problems/k-radius-subarray-averages/

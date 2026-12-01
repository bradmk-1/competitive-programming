class Solution {
    public long countGood(int[] nums, int k) {
        int l = 0, r = 0;
        long res = 0;
        Map<Integer, Long> freq = new HashMap<>();
        long pairCnt = 0;

        while (r < nums.length) {
            pairCnt += freq.getOrDefault(nums[r], 0L);
            freq.merge(nums[r], Long.valueOf(1), Long::sum);

            while (pairCnt >= k) {
                pairCnt -= freq.get(nums[l]) - 1;
                freq.computeIfPresent(nums[l], (_, v) -> v == 1 ?  null : v - 1);
                l++;
            }

            res += l;
            r++;
        }

        return res;
    }
}

// https://leetcode.com/problems/count-the-number-of-good-subarrays/

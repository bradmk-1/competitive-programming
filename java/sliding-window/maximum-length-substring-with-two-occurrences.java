class Solution {
    public int maximumLengthSubstring(String s) {
        int res = 0, l = 0, r = 0;
        Map<Character, Integer> freq = new HashMap<>();
        
        while (r < s.length()) {
            freq.merge(s.charAt(r), 1, Integer::sum);

            while (freq.values().stream().anyMatch(v -> v > 2)) {
                freq.computeIfPresent(s.charAt(l), (k, v) -> v == 1 ? null : --v);
                l++;
            }
            
            res = Math.max(res, r - l + 1);
            r++;
        }
        
        return res;
    }
}

// https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/

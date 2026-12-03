class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0){
            return 0;
        }
        if (s.trim().length() == 0) {
            return 1;
        }
        int len = s.length();
        int left = 0, right = 0;
        Integer[] mp = new Integer[300];

        int res = Integer.MIN_VALUE;

        while (right < len) {
            if (mp[s.charAt(right)] != null && mp[s.charAt(right)]>=left) {
                res = Math.max(res, right - left);
                left = mp[s.charAt(right)]+1;
            }
            mp[s.charAt(right)] = right;
            right++;
        }

        res = Math.max(res, right - left);
        return res;
    }
}

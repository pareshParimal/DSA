class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0, right = 0;
        int len = s.length();
        int count = 0;
          int res = 0;
        for (int i = 0; i < 26; i++) {
            left = 0;
            right = 0;
            count = 0;
            char ch = (char) ('A' + i);
            while (right < len) {
                if (ch != s.charAt(right)) {
                    if (count >= k) {
                        res = Math.max(res, right - left);
                        while (s.charAt(left) == ch) {
                            left++;
                        }
                        left++;
                        count--;
                        right--;
                    } else {
                        count++;
                    }
                }
                right++;
                // res = Math.max(res, right - left);
            }
            res = Math.max(res, right - left);
        }
        return res;
    }
}

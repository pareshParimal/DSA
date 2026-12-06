class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int len1 = s1.length();
        int len2 = s2.length();
        if (len1 > len2) {
            return false;
        }
        int[] counts1 = new int[26];
        int[] counts2 = new int[26];

        for (int i = 0; i < len1; i++) {
            counts1[s1.charAt(i) - 'a']++;
            // counts2[s2.charAt(i) - 'a']++;
        }
        // call match function
        // if (match(counts1, counts2)) {
        //     return true;
        // // }
        int left = 0;
        int right = 0;
        while (right < len2) {
            counts2[s2.charAt(right) - 'a']++;
            right++;
            if (right - left == len1) {
                if (match(counts1, counts2)) {
                    return true;
                } else {
                    counts2[s2.charAt(left) - 'a']--;
                    left++;
                }
            }
        }
        return false;
    }

    boolean match(int[] arr1, int[] arr2) {
        for (int i = 0; i < 26; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }
}

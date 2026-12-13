class Solution {
    public String minWindow(String s, String t) {
        int[] countT = new int[256];
        int[] countS = new int[256];

        for (char c : t.toCharArray()) {
            countT[c - 'A']++;
        }

        int left = 0, right = 0;
        int lenS = s.length();
        int lenT = t.length();

        int resLeft = 0;
        int resRight = 0;

        int min =Integer.MAX_VALUE;

        while (right < lenS) {
            countS[s.charAt(right) - 'A']++;
            right++;
            if (right - left >= lenT) {
                while (match(countT, countS)) {
                    if(right-left < min  ){
                        resLeft = left;
                        resRight = right;
                        min = resRight-resLeft;
                    }
                    countS[s.charAt(left) - 'A']--;
                    left++;
                }
            }
        }

        if (resRight == 0) {
            return "";
        } else {
            return s.substring(resLeft, resRight);
        }
    }

    boolean match(int[] small, int[] big) {
        for (int i = 0; i < 256; i++) {
            if (small[i] > big[i]) {
                return false;
            }
        }
        return true;
    }
}

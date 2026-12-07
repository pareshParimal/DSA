class Solution {
    public String minWindow(String s, String t) {
        int lenSmall = t.length();
        int lenBig = s.length();
        if (lenSmall > lenBig) {
            return "";
        }

        int[] small = new int[128];
        int[] big = new int[128];
        int resLeft = 0;
        int resRight = 0;

        for (int i = 0; i < lenSmall; i++) {
            small[t.charAt(i)]++;
        }

        int left = 0, right = 0;
        int res = Integer.MAX_VALUE;
        boolean flag = true;

        while (right < lenBig) {
            big[s.charAt(right)]++;
            right++;
            // if (right - left >= lenSmall) {
            //     if (contains(small, big)) {
            //         // res = Math.min(res, right - left);

            //         System.out.println("contains is true and "
            //             + "left is " + left + " and right is " + right);

            //         if (res > right - left) {
            //             res = right - left;
            //             resLeft = left;
            //             resRight = right;
            //         }
            //         // remove from left till not contains is true to optimise length
            //         while (right - left >= lenSmall) {
            //             System.out.println(" in optimisation  and "
            //             + "left is " + left + " and right is " + right);
            //             if (contains(small, big)) {
            //                 System.out.println(" in optimisation  and  cotains check and "
            //             + "left is " + left + " and right is " + right);
            //                 if (res > right - left) {
            //                     res = right - left;
            //                     resLeft = left;
            //                     resRight = right;
            //                 }
            //             }
            //             big[s.charAt(left)]--;
            //             left++;
            //         }
            //     }
            // }

            while (contains(small, big)) {
                if (res > right - left) {
                    res = right - left;
                    resLeft = left;
                    resRight = right;
                }

                big[s.charAt(left)]--;
                left++;
            }
        }

        return res == Integer.MAX_VALUE ? "" : s.substring(resLeft, resRight);
    }

    boolean contains(int[] small, int[] big) {
        for (int i = 0; i < 128; i++) {
            if (small[i] > big[i]) {
                return false;
            }
        }

        return true;
    }
}

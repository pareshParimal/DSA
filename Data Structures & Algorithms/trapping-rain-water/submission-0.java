class Solution {
    public int trap(int[] height) {
        int len = height.length;
        int[] preLeft = new int[len];
        int[] preRight = new int[len];

        for (int i = 1; i < len; i++) {
            if (preLeft[i - 1] > height[i]) {
                preLeft[i] = preLeft[i - 1];
            } else if (height[i - 1] > height[i]) {
                preLeft[i] = height[i - 1];
            }
            if (preRight[len - i] > height[len - i - 1]) {
                preRight[len - i - 1] = preRight[len - i];
            } else if (height[len - i] > height[len - i - 1]) {
                preRight[len - i - 1] = height[len - i];
            }
        }
        int res = 0;
        for (int i = 0; i < len; i++) {
            res += Math.max((Math.min(preLeft[i], preRight[i]) - height[i]), 0);
        }
        return res;
    }
}

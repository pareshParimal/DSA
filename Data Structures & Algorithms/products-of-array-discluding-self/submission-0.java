class Solution {
    public int[] productExceptSelf(int[] nums) {
        int preLeft = 1;
        int preRight = 1;
        int len = nums.length;

        int[] ans = new int[len];

        for (int i = 0; i < len; i++) {
            ans[i] = preLeft;
            preLeft = preLeft * nums[i];
        }

        for (int i = len - 1; i >= 0; i--) {
            ans[i] = ans[i] * preRight;
            preRight = preRight * nums[i];
        }

        return ans;
    }
}

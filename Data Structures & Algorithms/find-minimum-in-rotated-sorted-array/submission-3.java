class Solution {
    public int findMin(int[] nums) {
        int st = 0, en = nums.length - 1;
        int mid;
        while (st < en) {
            if (nums[st] < nums[en]) {
                return nums[st];
            }
            mid = st + (en - st) / 2;
            if (nums[mid] >= nums[st]) {
                st = mid + 1;
            } else {
                en = mid;
            }
        }

        return nums[st];
    }
}

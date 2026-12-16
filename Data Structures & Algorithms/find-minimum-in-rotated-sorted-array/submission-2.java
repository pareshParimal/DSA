class Solution {
    public int findMin(int[] nums) {
        int start = 0;
        int end = nums.length - 1;

        int mid = 0;

        while (start < end) {
            if (end - start == 1) {
                return Math.min(nums[start], nums[end]);
            }
            mid = start + (end - start) / 2;
            if (nums[mid] < nums[mid + 1] && nums[mid] < nums[mid - 1]) {
                return nums[mid];
            } else if (nums[start] < nums[end]) {
                end = mid - 1;
            } else {
                if (nums[mid] < nums[start]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }

        return nums[start];
    }
}

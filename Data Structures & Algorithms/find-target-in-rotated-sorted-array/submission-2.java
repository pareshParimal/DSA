class Solution {
    public int search(int[] nums, int target) {
        int st = 0;
        int en = nums.length - 1;
        int mid;

        while (st < en) {
            mid = st + (en - st) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (nums[st] < nums[en]) {
                if (target > nums[mid]) {
                    st = mid + 1;
                } else {
                    en = mid - 1;
                }
            } else {
                if (nums[mid] >= nums[st]) {
                    if (target > nums[mid]) {
                        st = mid + 1;
                    } else if (target > nums[en]) {
                        en = mid - 1;
                    } else {
                        st = mid + 1;
                    }
                } else {
                    if (target < nums[mid] || target > nums[en]) {
                        en = mid - 1;
                    } else {
                        st = mid + 1;
                    }
                }
            }
        }

        return nums[st] == target ? st : -1;
    }
}

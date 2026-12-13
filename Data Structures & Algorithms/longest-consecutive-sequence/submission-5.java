class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        Set<Integer> set = new HashSet<>();
        int total = 0;
        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
            set.add(num);
            // total++;
        }
        total = set.size();
        //int num = min;
        int count = 0;
        int res = 1;
        for (int num :set) {
            if (num != Integer.MIN_VALUE && set.contains(num - 1)) {
                //num++;
                continue;
            }

            while (num != Integer.MAX_VALUE && set.contains(num)) {
                count++;
                num++;
            }
            res = Math.max(res, count);
            if (res > total / 2) {
                break;
            }
            count = 0;
            num++;
        }
        return res;
    }
}

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        int len = nums.length;
        int[] res = new int[len - k + 1];
        int ind = 0;
        for (int i = 0; i < len; i++) {
            pq.offer(new int[] {nums[i], i});
            if (i >= k - 1) {
                while (pq.peek()[1] < i + 1 - k) {
                    pq.poll();
                }
                res[ind++] = pq.peek()[0];
            }
        }
        return res;
    }
}

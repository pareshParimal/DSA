class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for (int i = 0; i < k - 1; i++) {
            maxHeap.offer(new int[] {nums[i], i});
        }

        int len = nums.length;
        int left = 0;
        List<Integer> list = new ArrayList<>();

        for (int j = k - 1; j < len; j++) {
            maxHeap.offer(new int[] {nums[j], j});
            while (maxHeap.peek()[1] < left) {
                maxHeap.poll();
            }
            list.add(maxHeap.peek()[0]);

            left++;
        }

        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}

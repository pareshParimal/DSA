class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int num = newInterval[0];

        int left = 0;
        int right = intervals.length;
        int mid;
        while (left < right) {
            mid = left + (right - left) / 2;
            if (intervals[mid][0] > num) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        int j = 0;
        List<int[]> list = new ArrayList<>();
        for (int[] interval : intervals) {
            if (j == left) {
                list.add(newInterval);
                list.add(interval);
                newInterval = null;
            } else {
                list.add(interval);
            }
            j++;
        }
        if (newInterval != null) {
            list.add(newInterval);
        }
        List<int[]> merged = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (merged.size() == 0 || merged.get(merged.size() - 1)[1] < list.get(i)[0]) {
                merged.add(list.get(i));

            } else {
                merged.get(merged.size() - 1)[1] =
                    Math.max(merged.get(merged.size() - 1)[1], list.get(i)[1]);
            }
        }


        return merged.toArray(new int[merged.size()][]);
    }
}

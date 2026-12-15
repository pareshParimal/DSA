class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int end = Integer.MAX_VALUE;
        int start = 1;
        int mid;
        while (start < end) {
            mid = start + (end - start) / 2;
            if (isValid(piles, mid, h)) {
                end = mid;
                //System.out.println(" valid and end is "+ end);
            } else {
                start = mid + 1;
                //System.out.println("not  valid and start is "+ start);
            }
        }
        return start ;
    }

    boolean isValid(int[] piles, int k, int h) {
        //System.out.println("trying with k "+ k);
        int hour = 0;
        for (int pile : piles) {
            hour += ((pile+k-1) / k);
            if (hour > h) {
                return false;
            }
        }
        return true;
    }
}

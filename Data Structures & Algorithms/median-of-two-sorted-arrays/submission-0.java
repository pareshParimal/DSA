class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int [] arr ;
        if(nums1.length > nums2.length){
            arr = nums1;
            nums1= nums2;
            nums2 = arr;
        }
        int len =  nums1.length + nums2.length;
        int half = len/2;
        int left = 0;
        int right = nums1.length;
        while(true){

            int i = left + (right-left)/2;
            int j = half - i ;

            int aleft = i>0?nums1[i-1]:Integer.MIN_VALUE;
            int aright = i<nums1.length?nums1[i]:Integer.MAX_VALUE;

            int bleft = j>0?nums2[j-1]:Integer.MIN_VALUE;
            int bright = j<nums2.length?nums2[j]:Integer.MAX_VALUE;

            if(aleft<=bright && bleft <=aright){
                if(len%2!=0){
                    return Math.min(aright, bright);
                }else{
                    return (double) (Math.max(aleft,bleft)+Math.min(aright,bright))/2;
                }
            }else if(aleft>bright){
                right = i-1;
            }else{
                left = i+1;
            }
        }           
    }
}

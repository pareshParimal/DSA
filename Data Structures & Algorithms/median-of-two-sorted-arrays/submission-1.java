class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int len = nums1.length + nums2.length ;
        int half = len/2;
        int [] arr ;
        if(nums1.length > nums2.length){
            arr = nums1;
            nums1 = nums2;
            nums2 = arr;
        }

        int st = 0;
        int en = nums1 .length ;
        //we consider how many elements taking from num1
        //(range from 0 to all)
        int i,j ;
        while(true){
            i = st + (en-st)/2;
            j = half - i ;

            int left1 = (i>0?nums1[i-1]:Integer.MIN_VALUE);//1
            int right1 = (i>=nums1.length?Integer.MAX_VALUE:nums1[i]);//3

            int left2 = (j>0?nums2[j-1]:Integer.MIN_VALUE);//2
            int right2 = (j>=nums2.length?Integer.MAX_VALUE:nums2[j]);//4

            if(left1<=right2 && left2<=right1){
                if((nums1.length + nums2.length)%2 !=0){
                   return  Math.min(right1,right2);
                }else{
                    // return (double) (Math.max(aleft,bleft)+Math.min(aright,bright))/2;
                    return (double) (Math.max(left1,left2)+Math.min(right1,right2)) /2;
                }
            }else if(left1>right2){
                en = i-1;
            }else{
                st = i+1;
            }
        }
    }
}

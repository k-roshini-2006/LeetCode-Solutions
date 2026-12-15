class Solution {
    public long minSum(int[] nums1, int[] nums2) {
        long zero1=0;
        long sum1=0;
        for(int x:nums1){
            if(x==0){
                zero1++;
            }
            sum1+=x;
        }
        long zero2=0;
        long sum2=0;
        for(int x:nums2){
            if(x==0){
                zero2++;
            }
            sum2+=x;
        }
        long min1=sum1+zero1;
        long min2=sum2+zero2;
        return ((min1<min2 && zero1==0) || (min2<min1 && zero2==0)) ? -1 : Math.max(min1,min2);
    }
}
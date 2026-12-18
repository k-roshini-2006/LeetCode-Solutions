class Solution {
    public long minSum(int[] nums1, int[] nums2) {
        long sum1=0,zero1=0;
        for(int x:nums1){
            sum1+=x;
            if(x==0){
                zero1++;
            }
        }
        long sum2=0,zero2=0;
        for(int x:nums2){
            sum2+=x;
            if(x==0){
                zero2++;
            }
        }
        long min1=sum1+zero1;
        long min2=sum2+zero2;
        if((min1<min2 && zero1==0)||(min2<min1 && zero2==0)){
            return -1;
        }
        else{
            return Math.max(min1,min2);
        }
    }
}
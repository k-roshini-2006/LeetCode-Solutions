public class Solution {
    public long MinSum(int[] nums1, int[] nums2) {
        long sum1=0;
        long zero1=0;
        long sum2=0;
        long zero2=0;
        foreach(int x in nums1){
            sum1+=x;
            if(x==0) zero1++;
        }
        foreach(int x in nums2){
            sum2+=x;
            if(x==0) zero2++;
        }
        long min1=sum1+zero1;
        long min2=sum2+zero2;
        return ((min1<min2 && zero1==0) ||(min2<min1 && zero2==0)) ? -1 : Math.Max(min1,min2);
    }
}
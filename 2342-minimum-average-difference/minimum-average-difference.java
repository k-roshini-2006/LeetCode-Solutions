class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i:nums){
            sum+=i;
        }
        long minDiff=Long.MAX_VALUE;
        int result=0;
        long prefix=0;
        for(int i=0;i<nums.length;i++){
            prefix+=nums[i];
            long leftavg=prefix/(i+1);
            long rightavg=0;
            if(i!=n-1){
                rightavg=(sum-prefix)/(n-i-1);
            }
            long diff=Math.abs(leftavg-rightavg);
            if(diff<minDiff){
                minDiff=diff;
                result=i;
            }
        }
        return result;
    }
}




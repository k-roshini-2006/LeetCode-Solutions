public class Solution {
    public int MaxSubarraySumCircular(int[] nums) {
        int n=nums.Length;
        int minSum=int.MaxValue,maxSum=int.MinValue;
        int currMax=0,currMin=0;
        int total=0;
        for(int i=0;i<n;i++){
            currMax+=nums[i];
            maxSum=Math.Max(maxSum,currMax);
            if(currMax<0){
                currMax=0;
            }
            currMin+=nums[i];
            minSum=Math.Min(minSum,currMin);
            if(currMin>0){
                currMin=0;
            }
            total+=nums[i];
        }
        if(maxSum<0){
            return maxSum;
        }
        int cir=total-minSum;
        return Math.Max(maxSum,cir);
    }
}
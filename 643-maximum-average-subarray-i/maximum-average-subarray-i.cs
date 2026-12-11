public class Solution {
    public double FindMaxAverage(int[] nums, int k) {
        int left=0;
        int sum=0;
        int max=int.MinValue;
        for(int right=0;right<nums.Length;right++){
            sum+=nums[right];
            if(right-left+1==k){
                max=Math.Max(max,sum);
                sum-=nums[left];
                left++;
            }
        }
        return (double)max/k;
    }
}
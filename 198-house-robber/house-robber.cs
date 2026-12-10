public class Solution {
    public int Rob(int[] nums) {
        int n=nums.Length;
        int[] dp=new int[n];
        if(n==1){
            return nums[0];
        }
        dp[0]=nums[0];
        dp[1]=Math.Max(nums[0],nums[1]);
        for(int i=2;i<n;i++){
            int pick=dp[i-2]+nums[i];
            int not_pick=dp[i-1];
            dp[i]=Math.Max(pick,not_pick);
        }
        return dp[n-1];
    }
}
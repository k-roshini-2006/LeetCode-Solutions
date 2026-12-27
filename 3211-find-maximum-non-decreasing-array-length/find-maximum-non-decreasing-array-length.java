class Solution {
    public int findMaximumLength(int[] nums) {
        int n=nums.length;
        int[] pre=new int[n+2];
        int[] dp=new int[n+1];
        long[] q=new long[n+1];
        for(int i=1;i<=n;i++){
            q[i]=q[i-1]+nums[i-1];
        }
        
        for(int i=0,j=1;j<=n;j++){
            i=Math.max(i,pre[j]);
            dp[j]=dp[i]+1;
            int k=Arrays.binarySearch(q,2*q[j]-q[i]);
            if(k<0) k=-k-1;
            pre[k]=j;
        }
        return dp[n];
    }
}
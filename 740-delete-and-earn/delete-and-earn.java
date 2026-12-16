class Solution {
    public int deleteAndEarn(int[] nums) {
        int max=0;
        for(int x:nums){
            max=Math.max(max,x);
        }
        int[] p=new int[max+1];
        for(int x:nums){
            p[x]+=x;
        }
        int[] dp=new int[max+1];
        dp[0]=p[0];
        if(max>=1){
            dp[1]=Math.max(p[0],p[1]);
        }
        int ans=0;
        for(int i=2;i<=max;i++){
            int pick=p[i]+dp[i-2];
            int notPick=dp[i-1];
            dp[i]=Math.max(pick,notPick);
        }
        return dp[max];

    }
}
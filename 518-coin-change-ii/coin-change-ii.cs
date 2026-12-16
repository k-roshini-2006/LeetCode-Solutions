public class Solution {
    public int Change(int amount, int[] coins) {
        int[] dp=new int[amount+1];
        dp[0]=1;
        foreach(int c in coins){
            for(int i=c;i<=amount;i++){
                dp[i]+=dp[i-c];
            }
        }
        return dp[amount];
    }
}
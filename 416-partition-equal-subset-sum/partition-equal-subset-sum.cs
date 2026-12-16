public class Solution {
    public bool CanPartition(int[] nums) {
        int sum=0;
        foreach(int x in nums){
            sum+=x;
        }
        if(sum % 2 != 0){
            return false;
        }
        int target=sum/2;
        bool[] dp=new bool[target+1];
        dp[0]=true;
        foreach(int y in nums){
            for(int i=target;i>=y;i--){
                dp[i]=dp[i]||dp[i-y];
            }
        }
        return dp[target];;
    }
}
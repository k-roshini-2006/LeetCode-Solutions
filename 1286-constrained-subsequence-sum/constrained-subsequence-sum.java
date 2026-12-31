class Solution {
    public int constrainedSubsetSum(int[] nums, int k) {
        int n=nums.length;
        Deque<Integer> dq=new ArrayDeque<>();
        int[] dp=new int[n]; 
        int ans=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            while(!dq.isEmpty() && i-dq.peekFirst()>k){
                dq.pollFirst();
            }
            int best=0;
            if(!dq.isEmpty()){
                best=Math.max(0,dp[dq.peekFirst()]);
            }
            dp[i]=nums[i]+best;
            ans=Math.max(ans,dp[i]);
            while(!dq.isEmpty() && dp[dq.peekLast()]<=dp[i]){
                dq.pollLast();
            }
            dq.addLast(i);
        }  
        return ans;
    }
}
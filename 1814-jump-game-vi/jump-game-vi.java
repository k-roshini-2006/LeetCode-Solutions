class Solution {
    public int maxResult(int[] nums, int k) {
        int n=nums.length;
        int[] dp=new int[n];
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!dq.isEmpty() && i-dq.peekFirst()>k){
                dq.pollFirst();
            }
            int best=0;
            if(!dq.isEmpty()){
                best=dp[dq.peekFirst()];
            }
            dp[i]=nums[i]+best;
            while(!dq.isEmpty() && dp[dq.peekLast()]<=dp[i]){
                dq.pollLast();
            }
            dq.addLast(i);
        }
        return dp[n-1];
    }
}
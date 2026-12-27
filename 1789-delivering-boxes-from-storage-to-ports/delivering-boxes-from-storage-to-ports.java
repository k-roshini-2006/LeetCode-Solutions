class Solution {
    public int boxDelivering(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        long[] weight=calculateWeight(boxes);
        int[] changes=calculateChanges(boxes);
        int ans=calculateDP(boxes,weight,changes,maxBoxes,maxWeight);
        return ans;
    }
    public long[] calculateWeight(int[][] boxes){
        int n=boxes.length;
        long[] weight=new long[n+1];
        for(int i=0;i<n;i++){
            weight[i+1]=weight[i]+boxes[i][1];
        }
        return weight;
    }
    public int[] calculateChanges(int[][] boxes){
        int n=boxes.length;
        int[] change=new int [n];
        for(int i=1;i<n;i++){
            change[i]=change[i-1];
            if(boxes[i][0]!=boxes[i-1][0]){
                change[i]++;
            }
        }
        return change;
    }
    public int calculateDP(int[][] boxes,long[] weight,int[] change,int maxBoxes,int maxWeight){
        int n=boxes.length;
        int[] dp=new int[n+1];
        dp[0]=0;
        Deque<Integer> dq=new ArrayDeque<>();
        dq.add(0);
        for(int i=1;i<=n;i++){
            while(!dq.isEmpty() && i-dq.peekFirst()>maxBoxes || weight[i]-weight[dq.peekFirst()]>maxWeight){
                dq.pollFirst();
            }
            int front=dq.peekFirst();
            dp[i]=dp[front]+change[i-1]-change[front]+2;
            if(i<n){
                while(!dq.isEmpty() && dp[dq.peekLast()]-change[dq.peekLast()]>=dp[i]-change[i]){
                    dq.pollLast();
                }
            }
            dq.addLast(i);
        }
        return dp[n];
    }
}
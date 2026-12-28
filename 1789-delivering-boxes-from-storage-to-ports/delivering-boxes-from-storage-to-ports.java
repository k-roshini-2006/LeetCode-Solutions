class Solution {
    public int boxDelivering(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        int n=boxes.length;
        long[] weight=calcWeight(boxes);
        int[] changes=calcChanges(boxes);
        int ans=calcDP(boxes,maxBoxes,maxWeight,weight,changes);
        return ans;
    }
    public long[] calcWeight(int[][] boxes){
        int n=boxes.length;
        long[] weight=new long[n+1];
        for(int i=0;i<n;i++){
            weight[i+1]=weight[i]+boxes[i][1];
        }
        return weight;
    }
    public int[] calcChanges(int[][] boxes){
        int n=boxes.length;
        int[] changes=new int[n];
        for(int i=1;i<n;i++){
            changes[i]=changes[i-1];
            if(boxes[i][0]!=boxes[i-1][0]){
                changes[i]++;
            }
        }
        return changes;
    }
    public int calcDP(int[][] boxes,int maxBoxes,int maxWeight,long[] weight,int[] changes){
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
            dp[i]=dp[front]+changes[i-1]-changes[front]+2;
            if(i<n){
                while(!dq.isEmpty() && dp[dq.peekLast()]-changes[dq.peekLast()] >=dp[i]-changes[i]){
                    dq.pollLast();
                }
                dq.addLast(i);
            }
        }
        return dp[n];
    }
}
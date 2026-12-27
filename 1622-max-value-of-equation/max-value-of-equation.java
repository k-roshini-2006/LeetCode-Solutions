class Solution {
    public int findMaxValueOfEquation(int[][] points, int k) {
        int n=points.length;
        Deque<Integer> dq=new ArrayDeque<>();
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            while(!dq.isEmpty() && points[i][0]-points[dq.peekFirst()][0]>k){
                dq.pollFirst();
            }
            if(!dq.isEmpty()){
                int j=dq.peekFirst();
                int x1=points[i][0];
                int x2=points[j][0];
                int y1=points[i][1];
                int y2=points[j][1];
                int val=y1+y2+Math.abs(x1-x2);
                max=Math.max(max,val);
            }
            while(!dq.isEmpty() && points[dq.peekLast()][1]-points[dq.peekLast()][0]<=points[i][1]-points[i][0]){
                dq.pollLast();
            }
            dq.addLast(i);
        }
        return max;
    }
}
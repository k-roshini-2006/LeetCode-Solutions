class Solution {
    public int findMaxValueOfEquation(int[][] points, int k) {
        Deque<Integer> dq=new ArrayDeque<>();
        int n=points.length;
        int max=Integer.MIN_VALUE;
        for(int j=0;j<n;j++){
            while(!dq.isEmpty() && points[j][0]-points[dq.peekFirst()][0]>k){
                dq.pollFirst();
            }
            if(!dq.isEmpty()){
                int i=dq.peekFirst();
                int val=points[i][1]-points[i][0]+
                        points[j][1]+points[j][0];
                max=Math.max(max,val);
            }
            while(!dq.isEmpty() && points[dq.peekLast()][1]-points[dq.peekLast()][0]<=points[j][1]-points[j][0]){
                dq.pollLast();
            }
            dq.addLast(j);
        }
        return max;
    }
}
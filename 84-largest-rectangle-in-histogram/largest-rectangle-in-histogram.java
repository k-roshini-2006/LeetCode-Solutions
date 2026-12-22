class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        Stack<Integer> st=new Stack<>();
        int area=0;
        int max=0;
        for(int i=0;i<=heights.length;i++){
            int curr=(i==n) ? 0 :heights[i];
            while(!st.isEmpty() && heights[st.peek()]>curr){
                int width;
                int h=heights[st.pop()];
                if(st.isEmpty()) width=i;
                else width=i-st.peek()-1;
                area=h*width;
                max=Math.max(max,area);
            }
            if(i<n){
                st.push(i);
            }
        }
    
        return max;
    }
}
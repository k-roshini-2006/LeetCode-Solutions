class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st=new Stack<>();
        int n=heights.length;
        int max=0;
        for(int i=0;i<=n;i++){
            int curr=(i==n) ? 0 : heights[i];
            while(!st.isEmpty() && heights[st.peek()]>curr){
                int width;
                int h=heights[st.pop()];
                if(st.isEmpty()) width=i;
                else width=i-st.peek()-1;
                int area=h*width;
                max=Math.max(max,area);
            }
            if(i<n) st.push(i);
        }
        return max;
    }
}
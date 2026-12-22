public class Solution {
    public int LargestRectangleArea(int[] heights) {
        int n=heights.Length;
        Stack<int> st=new Stack<int>();
        int max=0;
        int area=0;
        for(int i=0;i<=n;i++){
            int curr = (i==n) ? 0 : heights[i];
            while(st.Count>0 && heights[st.Peek()]>curr){
                int h=heights[st.Pop()];
                int width = st.Count==0 ? i : i-st.Peek()-1;
                area=h*width;
                max=Math.Max(max,area);
            }
            if(i<n) st.Push(i);
        }
        return max;
    }
}
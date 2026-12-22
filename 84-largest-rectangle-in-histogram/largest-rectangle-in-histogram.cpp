class Solution {
public:
    int largestRectangleArea(vector<int>& heights) {
        int n=heights.size();
        stack<int> st;
        int maxi=0;
        int area=0;
        for(int i=0;i<=n;i++){
            int curr=(i==n) ? 0 :heights[i];
            while(!st.empty() && heights[st.top()]>curr){
                int width;
                int h=heights[st.top()];
                st.pop();
                if(st.empty()) width=i;
                else{
                    width=i-st.top()-1;
                    // st.pop();
                }
                area=h*width;
                maxi=max(maxi,area);
            }
            if(i<n) st.push(i);
        }
        return maxi;
    }
};
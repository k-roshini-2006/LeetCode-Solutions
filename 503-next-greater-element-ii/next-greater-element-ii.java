class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[n];
        Arrays.fill(ans,-1);
        for(int i=2*n-1;i>=0;i--){
            int curr=nums[i%n];
            while(!st.isEmpty() && st.peek()<=curr){
                st.pop();
            }
            if(i<n){
                if(!st.isEmpty()){
                    ans[i]=st.peek();
                }
            }
            st.push(curr);
        }
        return ans;
    }
}
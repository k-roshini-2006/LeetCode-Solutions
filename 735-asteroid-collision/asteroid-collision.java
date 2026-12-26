class Solution {
    public int[] asteroidCollision(int[] ast) {
        int n=ast.length;
        Stack<Integer> st=new Stack<>();
        for(int x:ast){
            if(x>0){
                st.push(x);
            }
            else{
                while(!st.isEmpty() && st.peek()>0 && st.peek()<Math.abs(x)){
                    st.pop();
                }
                if(st.isEmpty() || st.peek()<0){
                    st.push(x);
                }
                if(st.peek()==Math.abs(x)){
                    st.pop();
                }
            }
        }
            int[] ans=new int[st.size()];
            for(int i=st.size()-1;i>=0;i--){
                ans[i]=st.pop();
            }
            return ans;
    }
}
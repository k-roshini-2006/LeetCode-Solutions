class Solution {
    public int passThePillow(int n, int time) {
        Stack<Integer> st=new Stack<>();
        while(time>=0){
            st.push(1);
            for(int i=2;i<=n;i++){
                st.push(i);
                time--;
                if(time==0) return st.peek();
            }
            while(!st.isEmpty()){
                st.pop();
                if(st.isEmpty()) break;
                time--;
                if(time==0) return st.peek();
            }
        }
        return -1;

    }
}
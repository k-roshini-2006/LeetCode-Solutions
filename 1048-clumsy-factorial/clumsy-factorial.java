class Solution {
    public int clumsy(int n) {
        Stack<Integer> st=new Stack<>();
        st.push(n);
        n--;
        int op=0;
        int a=0;
        while(n>0){
            if(op==0){
                a=st.pop();
                st.push(a*n);
            }
            else if(op==1){
                a=st.pop();
                st.push(a/n);
            }
            else if(op==2){
                st.push(n);
            }
            else{
                st.push(-n);
            }
            op=(op+1)%4;
            n--;
        }
        int ans=0;
        while(!st.isEmpty()){
            ans+=st.pop();
        }
        return ans;
    }
}
class Solution {
    public int evalRPN(String[] tokens) {
        int a=0,b=0;
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            if(tokens[i].equals("+")){
                b=st.pop();
                a=st.pop();
                st.push(a+b);
            }
            else if(tokens[i].equals("-")){
                b=st.pop();
                a=st.pop();
                st.push(a-b);
            }
            else if(tokens[i].equals("*")){
                b=st.pop();
                a=st.pop();
                st.push(a*b);
            }
            else if(tokens[i].equals("/")){
                b=st.pop();
                a=st.pop();
                st.push(a/b);
            }
            else{
                st.push(Integer.parseInt(tokens[i]));
            }
        }
        return st.peek();
    }
}
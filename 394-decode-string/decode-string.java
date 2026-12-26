class Solution {
    public String decodeString(String s) {
        Stack<Integer> count=new Stack<>();
        Stack<StringBuilder> st=new Stack<>();
        int num=0;
        StringBuilder curr=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                num=num*10+(ch-'0');
            }
            else if(ch=='['){
                count.push(num);
                st.push(curr);
                curr=new StringBuilder();
                num=0;
            }
            else if(ch==']'){
                int c=count.pop();
                StringBuilder prev=st.pop();
                for(int i=0;i<c;i++){
                    prev.append(curr);
                }
                curr=prev;
            }
            else{
                curr.append(ch);
            }
        }
        return curr.toString();
        
    }
}
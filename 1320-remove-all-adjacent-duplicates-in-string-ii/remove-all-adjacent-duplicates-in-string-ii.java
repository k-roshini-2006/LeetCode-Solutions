class Solution {
    public String removeDuplicates(String s, int k) {
        Stack<int[]> st=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!st.isEmpty() && st.peek()[0]==ch){
                st.peek()[1]++;
                if(st.peek()[1]==k){
                    st.pop();
                }
            }
            else{
                st.push(new int[]{ch,1});
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int[] ch:st){
            sb.append((char)ch[0]);
            for(int i=1;i<ch[1];i++){
                sb.append((char)ch[0]);
            }
        }
        return sb.toString();
    }
}
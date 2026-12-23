class Solution {
    public String simplifyPath(String path) {
        String[] str=path.split("/");
        Stack<String> st=new Stack<>();
        for(int i=0;i<str.length;i++){
            if(str[i].equals(".")||str[i].equals("")){
                continue;
            }
            else if(str[i].equals("..")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }
            else{
                st.push(str[i]);
            }
        }
        StringBuilder sb=new StringBuilder();
        for(String s:st){
            sb.append("/");
            sb.append(s);
        }
        return sb.length()==0 ? "/" :sb.toString();
    }
}
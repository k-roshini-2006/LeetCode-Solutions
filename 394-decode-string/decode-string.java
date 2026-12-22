class Solution {
    public String decodeString(String s) {
        Stack<Integer> count=new Stack<>();
        Stack<StringBuilder> str=new Stack<>();
        StringBuilder curr=new StringBuilder();
        int num=0;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                num=num*10+(s.charAt(i)-'0');
            }
            else if(s.charAt(i)=='['){
                count.push(num);
                str.push(curr);
                curr=new StringBuilder();
                num=0;
            }
            else if(s.charAt(i)==']'){
                int c=count.pop();
                StringBuilder prev=str.pop();
                for(int j=0;j<c;j++){
                    prev.append(curr);
                }
                curr=prev;
            }
            else{
                curr.append(s.charAt(i));
            }
        }
        return curr.toString();
    }
}
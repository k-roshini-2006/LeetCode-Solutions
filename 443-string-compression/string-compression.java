class Solution {
    public int compress(char[] chars) {
        int n=chars.length;
        int read=0;
        int write=0;
        StringBuilder sb=new StringBuilder();
        while(read<n){
            char curr=chars[read];
            int count=0;
            while(read<n && chars[read]==curr){
                read++;
                count++;
            }
            chars[write]=curr;
            write++;
            sb.append(curr);
            if(count>1){
                String c=String.valueOf(count);
                for(char ch:c.toCharArray()){
                    sb.append(ch);
                    chars[write]=ch;
                    write++;
                }
            }
        }
        return sb.toString().length();
    }
}
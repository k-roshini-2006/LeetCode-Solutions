class Solution {
    public int compress(char[] chars) {
        int read=0;
        int write=0;
        int n=chars.length;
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
                    chars[write]=ch;
                    write++;
                    sb.append(ch);
                }
            }
        }
        return sb.toString().length();
    }
}
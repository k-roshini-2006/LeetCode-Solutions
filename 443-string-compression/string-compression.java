class Solution {
    public int compress(char[] chars) {
        int read=0;
        int write=0;
        int n=chars.length;
        StringBuilder sb=new StringBuilder();
        while(read<n){
            int count=0;
            char curr=chars[read];
            while(read<n && chars[read]==curr){
                read++;
                count++;
            }
            chars[write]=curr;
            write++;
            sb.append(curr);
            if(count>1){
                String c=String.valueOf(count);
                sb.append(c);
                for(char ch:c.toCharArray()){
                    chars[write]=ch;
                    write++;
                }
            }
        }
        return sb.length();
    }
}
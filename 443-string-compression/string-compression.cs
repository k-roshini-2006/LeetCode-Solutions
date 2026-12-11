public class Solution {
    public int Compress(char[] chars) {
        int read=0;
        int write=0;
        int n=chars.Length;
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
            sb.Append(curr);
            if(count>1){
                String c=count.ToString();
                sb.Append(c);
                foreach(char ch in c){
                    chars[write]=ch;
                    write++;
                }
            }
        }
        return sb.Length;
    }
}
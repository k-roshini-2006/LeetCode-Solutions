public class Solution {
    public string ReplaceDigits(string s) {
        char[] ch=s.ToCharArray();
        for(int i=0;i<ch.Length;i++){
            if(i%2!=0){
                ch[i]=(char)(ch[i-1]+ch[i]-'0');
            }
        }
        return new string(ch);
    }
}
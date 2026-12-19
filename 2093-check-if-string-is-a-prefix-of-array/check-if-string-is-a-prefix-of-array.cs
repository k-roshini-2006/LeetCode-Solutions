public class Solution {
    public bool IsPrefixString(string s, string[] words) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.Length;i++){
            sb.Append(words[i]);
            if(sb.ToString()==s){
                return true;
            }
            else if(sb.Length>s.Length){
                return false;
            }
        }
        return false;
    }
}
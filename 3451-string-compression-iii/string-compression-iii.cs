public class Solution {
    public string CompressedString(string word) {
        int n=word.Length;
        StringBuilder sb=new StringBuilder();
        int i=0,j=0;
        while(j<n){
            int count=0;
            while(j<n && word[i]==word[j] && count<9){
                j++;
                count++;
            }
            sb.Append(count).Append(word[i]);
            i=j;
        }
        return sb.ToString();
    }
}
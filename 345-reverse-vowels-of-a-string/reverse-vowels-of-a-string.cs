public class Solution {
    public string ReverseVowels(string s) {
        List<char> vowel=new List<char>();
        foreach(char c in s){
            if(isVowel(c)){
                vowel.Add(c);
            }
        }
        vowel.Reverse();
        int j=0;
        char[] ch=s.ToCharArray();
        for(int i=0;i<ch.Length;i++){
            if(isVowel(ch[i])){
                ch[i]=vowel[j];
                j++;
            }
        }
        return new String(ch);
    }
    public bool isVowel(char ch){
        return "AEIOUaeiou".IndexOf(ch)!=-1;
    }
}
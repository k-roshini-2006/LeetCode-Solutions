public class Solution {
    public IList<string> LetterCombinations(string digits) {
        Dictionary<char,string> mp=new Dictionary<char,string>();
        IList<string> list=new List<string>();
        mp.Add('2',"abc");
        mp.Add('3',"def");
        mp.Add('4',"ghi");
        mp.Add('5',"jkl");
        mp.Add('6',"mno");
        mp.Add('7',"pqrs");
        mp.Add('8',"tuv");
        mp.Add('9',"wxyz");
        backtrack(digits,0,"",list,mp);
        return list;
    }
    public void backtrack(string digits,int index,string curr,IList<string> list,Dictionary<char,string> mp){
        if(index==digits.Length){
            list.Add(curr);
            return;
        }
        string letters=mp[digits[index]];
        for(int i=0;i<letters.Length;i++){
            char ch=letters[i];
            backtrack(digits,index+1,curr+ch,list,mp);
        }
    }
}
using System;
public class Solution {
    public string LongestCommonPrefix(string[] strs) {
        String prefix=strs[0];
        for(int i=0;i<strs.Length;i++){
            while(!strs[i].StartsWith(prefix)){
             prefix=prefix.Substring(0,prefix.Length-1);
            }
        }
        return prefix;
    }
}
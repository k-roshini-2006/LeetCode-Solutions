class Solution {
public:
    int maxVowels(string s, int k) {
        int left=0;
        int maxi=0;
        int count=0;
        for(int right=0;right<s.length();right++){
            if(isVowel(s[right])){
                count++;
            }
            if(right-left+1==k){
                maxi=max(maxi,count);
                if(isVowel(s[left])){
                    count--;
                }
                left++;
            }
        }
        return maxi;
    }
    bool isVowel(char ch){
        return string("AEIOUaeiou").find(ch)!=string::npos;
    }
};
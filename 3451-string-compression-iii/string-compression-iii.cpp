class Solution {
public:
    string compressedString(string word) {
        int n=word.length();
        int i=0,j=0;
        string sb="";
        while(j<n){
            int count=0;
            while(j<n && word[i]==word[j] && count<9){
                j++;
                count++;
            }
            sb+=to_string(count)+word[i];
            i=j;
        }
        return sb;
    }
};
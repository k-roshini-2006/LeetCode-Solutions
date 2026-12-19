class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        string sb="";
        for(int i=0;i<words.size();i++){
            sb+=words[i];
            if(sb==s){
                return true;
            }
            else if(sb.length()>s.length()){
                return false;
            }
        }
        return false;
    }
};
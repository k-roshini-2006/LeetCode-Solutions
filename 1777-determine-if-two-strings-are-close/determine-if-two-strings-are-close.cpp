class Solution {
public:
    bool closeStrings(string word1, string word2) {
        map<char,int> mp1;
        map<char,int> mp2; 
        for(char ch:word1){
            mp1[ch]++;
        }
        for(char ch:word2){
            mp2[ch]++;
        }
        for(auto entry:mp1){
            if(mp2.find(entry.first)==mp2.end()){
                return false;
            }
        }
        vector<int> list1;
        vector<int> list2;
        for(auto entry:mp1) list1.push_back(entry.second);
        for(auto entry:mp2) list2.push_back(entry.second);
        sort(list1.begin(),list1.end());
        sort(list2.begin(),list2.end());
        return list1==list2;
    }
};
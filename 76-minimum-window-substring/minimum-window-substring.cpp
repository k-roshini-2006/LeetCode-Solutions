class Solution {
public:
    string minWindow(string s, string t) {
        map<char,int> mp;
        for(char ch:t){
            mp[ch]++;
        }
        int left=0;
        int count=t.length();
        int mini=INT_MAX;
        int start=0;
        for(int right=0;right<s.length();right++){
            char ch=s[right];
            if(mp.find(ch)!=mp.end()){
                if(mp[ch]>0){
                    count--;
                }
                mp[ch]--;
            }
            while(count==0){
                if(right-left+1<mini){
                    mini=right-left+1;
                    start=left;
                }
                char remove=s[left];
                if(mp.find(remove)!=mp.end()){
                    mp[remove]++;
                    if(mp[remove]>0){
                        count++;
                    }
                }
                left++;
            }
        }
        return mini==INT_MAX ? "" : s.substr(start,mini);
    }
};
class Solution {
public:
    vector<vector<int>> findDifference(vector<int>& nums1, vector<int>& nums2) {
        map<int,int> mp1;
        map<int,int> mp2;
        for(int x:nums1){
            mp1[x]=1;
        }
        for(int x:nums2){
            mp2[x]=1;
        }
        vector<int> list1;
        vector<int> list2;
        for(auto x:mp1){
            if(mp2.find(x.first)==mp2.end()){
                list1.push_back(x.first);
            }
        }
        for(auto x:mp2){
            if(mp1.find(x.first)==mp1.end()){
                list2.push_back(x.first);
            }
        }
        vector<vector<int>> result;
        result.push_back(list1);
        result.push_back(list2);
        return result;
    }
};
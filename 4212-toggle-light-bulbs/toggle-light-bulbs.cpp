class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        unordered_set<int> set;
        for(int x:bulbs){
            if(set.contains(x)) set.erase(x);
            else set.insert(x);
        }
        vector<int> nums;
        for(int x:set){
            nums.push_back(x);
        }
        sort(nums.begin(),nums.end());
        return nums;
    }
};
class Solution {
public:
    vector<int> arrayChange(vector<int>& nums, vector<vector<int>>& op) {
        map<int,int> mp;
        for(int i=0;i<nums.size();i++){
            mp[nums[i]]=i;
        }
        for(int i=0;i<op.size();i++){
            if(mp.find(op[i][0])!=mp.end()){
                int idx=mp[op[i][0]];
                nums[idx]=op[i][1];
                mp[op[i][1]]=idx;
            }
        }
        return nums;
    }
};
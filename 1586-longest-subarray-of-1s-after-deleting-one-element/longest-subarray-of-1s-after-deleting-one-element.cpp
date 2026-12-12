class Solution {
public:
    int longestSubarray(vector<int>& nums) {
        int left=0;
        int zeroCount=0;
        int maxi=INT_MIN;
        for(int right=0;right<nums.size();right++){
            if(nums[right]==0){
                zeroCount++;
            }
            if(zeroCount>1){
                if(nums[left]==0){
                    zeroCount--;
                }
                left++;
            }
            maxi=max(maxi,right-left);
        }
        return maxi;
    }
};
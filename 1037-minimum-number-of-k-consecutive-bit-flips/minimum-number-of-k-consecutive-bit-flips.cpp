class Solution {
public:
    int minKBitFlips(vector<int>& nums, int k) {
        int left=0,count=0,ans=0;
        int n=nums.size();
        vector<int> flip(n);
        for(int right=0;right<n;right++){
            if(right-left==k){
                count^=flip[left];
                left++;
            }
            if(nums[right]==count){
                if(right+k>n) return -1;
                flip[right]=1;
                count^=1;
                ans++;
            }
        }
        return ans;
    }
};
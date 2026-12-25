class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n=nums.length;
        int left=0;
        int count=0;
        int[] flip =new int[n];
        int ans=0;
        for(int right=0;right<n;right++){
            if(right-left==k){
                count^=flip[left];
                left++;
            }
            if(nums[right]==count){
                if(right+k>n) return -1;
                flip[right]^=1;
                count^=1;
                ans++;
            }
        }
        return ans;
    }
}
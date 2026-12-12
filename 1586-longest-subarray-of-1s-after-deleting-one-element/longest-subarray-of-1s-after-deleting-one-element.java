class Solution {
    public int longestSubarray(int[] nums) {
        int zeroCount=0;
        int max=Integer.MIN_VALUE;
        int left=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                zeroCount++;
            }
            if(zeroCount>1){
                if(nums[left]==0){
                    zeroCount--;
                }
                left++;
            }
            max=Math.max(max,right-left);
        }
        return max;
    }
}
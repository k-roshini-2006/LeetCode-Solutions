public class Solution {
    public int LongestSubarray(int[] nums) {
        int left=0;
        int max=int.MinValue;
        int zeroCount=0;
        for(int right=0;right<nums.Length;right++){
            if(nums[right]==0){
                zeroCount++;
            }
            if(zeroCount>1){
                if(nums[left]==0){
                    zeroCount--;
                }
                left++;
            }
            max=Math.Max(max,right-left);
        }
        return max;
    }
}
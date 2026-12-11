public class Solution {
    public int LongestOnes(int[] nums, int k) {
        int zeroCount=0;
        int max=0;
        int left=0;
        for(int right=0;right<nums.Length;right++){
            if(nums[right]==0){
                zeroCount++;
            }
            if(zeroCount>k){
                if(nums[left]==0){
                    zeroCount--;
                }
                left++;
            }
            max=Math.Max(max,right-left+1);
        }
        return max;
    }
}
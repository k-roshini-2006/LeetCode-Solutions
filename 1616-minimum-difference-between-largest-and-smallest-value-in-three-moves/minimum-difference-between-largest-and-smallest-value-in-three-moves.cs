public class Solution {
    public int MinDifference(int[] nums) {
        int n=nums.Length;
        if(n<=4){
            return 0;
        }
        Array.Sort(nums);
        // int n=nums.Length;
        int a=Math.Min(nums[n-1]-nums[3],nums[n-2]-nums[2]);
        int b=Math.Min(nums[n-3]-nums[1],nums[n-4]-nums[0]);
        return Math.Min(a,b);
    }
}
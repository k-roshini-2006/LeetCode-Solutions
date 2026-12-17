class Solution {
    public int minDifference(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        if(n<=4){
            return 0;
        }
        int min1= Math.min(nums[n-4]-nums[0],nums[n-3]-nums[1]);
        int min2= Math.min(nums[n-2]-nums[2],nums[n-1]-nums[3]);
        return Math.min(min1,min2);
    }
}
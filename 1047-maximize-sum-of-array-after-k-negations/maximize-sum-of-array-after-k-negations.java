class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        while(k>0){
            int minIndex=0;
            for(int i=0;i<nums.length;i++){
                if(nums[minIndex]>nums[i]){
                    minIndex=i;
                }
            }
            nums[minIndex]=-nums[minIndex];
            k--;
        }
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int x:nums){
            sum+=x;
        }
        return sum;
    }
}
public class Solution {
    public int LargestSumAfterKNegations(int[] nums, int k) {
        while(k>0){
            int minIndex=0;
            for(int i=0;i<nums.Length;i++){
                if(nums[i]<nums[minIndex]){
                    minIndex=i;
                }
            }
            nums[minIndex]=-nums[minIndex];
            k--;
        }
        int sum=0;
        foreach(int x in nums){
            sum+=x;
        }
        return sum;
    }
}
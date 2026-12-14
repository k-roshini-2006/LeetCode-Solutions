public class Solution {
    public int MinimizeArrayValue(int[] nums) {
        int max=0;
        long sum=0;
        for(int i=0;i<nums.Length;i++){
            sum+=nums[i];
            int avg=(int)((sum+i)/(i+1));
            max=Math.Max(max,avg);
        }
        return max;
    }
}
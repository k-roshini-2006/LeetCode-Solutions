public class Solution {
    public int MaxProduct(int[] nums) {
        int product=1;
        int max=int.MinValue;
        for(int i=0;i<nums.Length;i++){
            product*=nums[i];
            max=Math.Max(max,product);
            if(product==0){
                product=1;
            }
        }
        product=1;
        for(int i=nums.Length-1;i>=0;i--){
            product*=nums[i];
            max=Math.Max(max,product);
            if(product==0){
                product=1;
            }
        }
        return max;
    }
}
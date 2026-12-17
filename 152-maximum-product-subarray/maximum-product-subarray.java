class Solution {
    public int maxProduct(int[] nums) {
        int product=1;
        int max=0;
        for(int x:nums){
            product*=x;
            max=Math.max(max,product);
            if(product==0){
                product=1;
            }
        }
        product=1;
        for(int i=nums.length-1;i>=0;i--){
            product*=nums[i];
            max=Math.max(max,product);
            if(product==0){
                product=1;
            }
        }
        return nums.length==1 ? nums[0] : max;
    }
}
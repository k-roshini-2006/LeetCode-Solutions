public class Solution {
    public int MinSwaps(int[] nums) {
        int n=nums.Length;
        int one=0;
        int zero=0;
        foreach(int x in nums){
            if(x==1) one++;
        }
        if(one==n || one==0){
            return 0;
        }
        int left=0;
        int min=int.MaxValue;
        for(int right=0;right<one+n-1;right++){
            if(nums[right % n]==0){
                zero++;
            }
            if(right-left+1>one){
                if(nums[left % n]==0){
                    zero--;
                }
                left++;
            }
            if(right-left+1==one) min=Math.Min(min,zero);
        }
        return min;
    }
}
public class Solution {
    public int RemoveDuplicates(int[] nums) {
        int i=1,j=0;
        while(i<nums.Length){
            if(nums[i]!=nums[j]){
                j++;
                nums[j]=nums[i];
            }
            i++;
        }
        return j+1;
    }
}
public class Solution {
    public int FindUnsortedSubarray(int[] nums) {
        int n=nums.Length;
        int[] copy=(int[])nums.Clone();
        Array.Sort(copy);
        int first=-1,last=-1;
        for(int i=0;i<n;i++){
            if(nums[i]!=copy[i]){
                if(first==-1){
                    first=i;
                }
                last=i;
            }
        }
        return first==-1 ? 0 : last-first+1;
    }
}
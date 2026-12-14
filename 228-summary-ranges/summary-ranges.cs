public class Solution {
    public IList<string> SummaryRanges(int[] nums) {
        IList<string> list=new List<string>();
        for(int i=0;i<nums.Length;i++){
            int start=nums[i];
            while(i<nums.Length-1 && nums[i+1]==nums[i]+1){
                i++;
            }
            int end=nums[i];
           list.Add(start==end ? start.ToString() : $"{start}->{end}");
        }
        return list;
    }
}
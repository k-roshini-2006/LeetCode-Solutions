public class Solution {
    public IList<IList<int>> SubsetsWithDup(int[] nums) {
        Array.Sort(nums);
        IList<IList<int>> list=new List<IList<int>>();
        backtrack(nums,new List<int>(),0,list);
        return list;
    }
    public void backtrack(int[] nums,IList<int> curr,int index,IList<IList<int>> list){
        list.Add(new List<int>(curr));
        for(int i=index;i<nums.Length;i++){
            if(i>index && nums[i-1]==nums[i]){
                continue;
            }
            curr.Add(nums[i]);
            backtrack(nums,curr,i+1,list);
            curr.RemoveAt(curr.Count-1);
        }
    }
}
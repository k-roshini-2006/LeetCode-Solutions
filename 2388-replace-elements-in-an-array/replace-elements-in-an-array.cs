public class Solution {
    public int[] ArrayChange(int[] nums, int[][] op) {
        Dictionary<int,int> mp=new Dictionary<int,int>();
        for(int i=0;i<nums.Length;i++){
            mp[nums[i]]=i;
        }
        for(int i=0;i<op.Length;i++){
            if(mp.ContainsKey(op[i][0])){
                int idx=mp[op[i][0]];
                nums[idx]=op[i][1];
                mp.Remove(op[i][0]);
                mp[op[i][1]]=idx;
            }
        }
        return nums;
    }
}
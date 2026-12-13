public class Solution {
    public int SingleNumber(int[] nums) {
        Dictionary<int,int> mp=new Dictionary<int,int>();
        foreach(int x in nums){
            mp[x]=mp.GetValueOrDefault(x)+1;
        }
        foreach(var entry in mp){
            if(entry.Value==1){
                return entry.Key;
            }
        }
        return -1;
    }
}
public class Solution {
    public IList<bool> KidsWithCandies(int[] candies, int extraCandies) {
        IList<bool> list=new List<bool>();
        int max=int.MinValue;
        foreach(int x in candies){
            max=Math.Max(max,x);
        }
        for(int i=0;i<candies.Length;i++){
            list.Add(candies[i]+extraCandies>=max);
        }
        return list;
    }
}
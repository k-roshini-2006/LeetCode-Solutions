public class Solution {
    public IList<int> ToggleLightBulbs(IList<int> bulbs) {
        var set=new HashSet<int>();
        foreach(int x in bulbs){
            if(set.Contains(x)) set.Remove(x);
            else set.Add(x);
        }
        List<int> list=new List<int>(set);
        list.Sort();
        return list;
    }
}
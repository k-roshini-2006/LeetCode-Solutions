public class Solution {
    public IList<IList<int>> FindDifference(int[] nums1, int[] nums2) {
        Dictionary<int,int> mp1=new Dictionary<int,int>();
        Dictionary<int,int> mp2=new Dictionary<int,int>();
        foreach(int a in nums1){
            mp1[a]=1;
        }
        foreach(int b in nums2){
            mp2[b]=1;
        }
        IList<int> list1=new List<int>();
        IList<int> list2=new List<int>();
        foreach(int c in mp1.Keys){
            if(!mp2.ContainsKey(c)){
                list1.Add(c);
            }
        }
        foreach(int d in mp2.Keys){
            if(!mp1.ContainsKey(d)){
                list2.Add(d);
            }
        }
        IList<IList<int>> result=new List<IList<int>>();
        result.Add(list1);
        result.Add(list2);
        return result;
    }
}
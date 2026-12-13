public class Solution {
    public IList<IList<int>> CombinationSum3(int k, int n) {
        IList<IList<int>> list=new List<IList<int>>();
        backtrack(k,n,1,new List<int>(),list);
        return list;
    }
    public void backtrack(int k,int n,int index,IList<int> curr,IList<IList<int>> list){
        if(n==0 && curr.Count()==k){
            list.Add(new List<int>(curr));
            return;
        }
        if(n<0 || curr.Count()>=k){
            return;
        }
        for(int i=index;i<=9;i++){
            curr.Add(i);
            backtrack(k,n-i,i+1,curr,list);
            curr.RemoveAt(curr.Count()-1);
        }
    }
}
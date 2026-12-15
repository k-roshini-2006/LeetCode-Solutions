public class Solution {
    public int FindMinFibonacciNumbers(int k) {
        IList<int> list=new List<int>();
        int a=1;
        list.Add(a);
        int b=1;
        list.Add(b);
        while(a+b<=k){
            int c=a+b;
            list.Add(c);
            a=b;
            b=c;
        }
        int count=0;
        for(int i=list.Count-1;i>=0;i--){
            if(list[i]<=k){
                k-=list[i];
                count++;
                if(k==0) break;
            }
        }
        return count;
    }
}
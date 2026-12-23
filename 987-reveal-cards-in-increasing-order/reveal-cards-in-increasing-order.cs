public class Solution {
    public int[] DeckRevealedIncreasing(int[] deck) {
        var q=new Queue<int>();
        Array.Sort(deck);
        int n=deck.Length;
        for(int i=0;i<n;i++){
            q.Enqueue(i);
        }
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            int index=q.Dequeue();
            ans[index]=deck[i];
            if(q.Count>0){
                q.Enqueue(q.Dequeue());
            }
        }
        return ans;

    }
}
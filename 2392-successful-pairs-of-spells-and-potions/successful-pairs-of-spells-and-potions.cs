public class Solution {
    public int[] SuccessfulPairs(int[] spells, int[] potions, long success) {
        Array.Sort(potions);
        int n=potions.Length;
        int[] result=new int[spells.Length];
        for(int i=0;i<spells.Length;i++){
            int left=0;
            int right=potions.Length-1;
            int index=n;
            while(left<=right){
                int mid=left+(right-left)/2;
                if((long)spells[i]*potions[mid]>=success){
                    index=mid;
                    right=mid-1;
                }
                else{
                    left=mid+1;
                }
            }
            result[i]=n-index;
        }
        return result;
    }
}
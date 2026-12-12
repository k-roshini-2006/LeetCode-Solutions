public class Solution {
    public int LargestAltitude(int[] gain) {
        int prefix=0;
        int max=0;
        for(int i=0;i<gain.Length;i++){
            prefix+=gain[i];
            max=Math.Max(max,prefix);
        }
        return max;
    }
}
public class Solution {
    public int FindMinArrowShots(int[][] points) {
        Array.Sort(points,(a,b) => a[1].CompareTo(b[1]));
        int start=points[0][0];
        int end=points[0][1];
        int arrow=1;
        for(int i=0;i<points.Length;i++){
            int currStart=points[i][0];
            int currEnd=points[i][1];
            if(currStart<=end){
                end=Math.Min(currEnd,end);
            }
            else{
                arrow++;
                start=currStart;
                end=currEnd;
            }
        }
        return arrow;
    }
}
public class Solution {
    public int MaxArea(int[] height) {
        int left=0;
        int right=height.Length-1;
        int area=0;
        while(left<right){
            int width=right-left;
            int h=Math.Min(height[left],height[right]);
            area=Math.Max(area,h*width);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return area;
    }
}
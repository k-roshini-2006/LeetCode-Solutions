public class Solution {
    public bool IncreasingTriplet(int[] nums) {
        int y=int.MaxValue;
        int z=int.MaxValue;
        foreach(int x in nums){
            if(x<=y){
                y=x;
            }
            else if(x<=z){
                z=x;
            }
            else{
                return true;
            }
        }
        return false;
    }
}
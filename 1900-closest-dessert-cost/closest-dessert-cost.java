class Solution {
    int ans;
    public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
         ans=baseCosts[0];
        for(int base:baseCosts){
            findCost(toppingCosts,0,base,target);
        }
        return ans;
    }
    public void findCost(int[] top ,int index,int total,int target){
        if(Math.abs(total-target)<Math.abs(ans-target) || Math.abs(total-target) == Math.abs(ans-target) && total<ans){
            ans=total;
        }
        if(index==top.length){
            return;
        }
        findCost(top,index+1,total,target);
        findCost(top,index+1,total+top[index],target);
        findCost(top,index+1,total+2*top[index],target);
    }
}
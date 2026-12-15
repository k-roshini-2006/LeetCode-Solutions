class Solution {
    public int findShortestSubArray(int[] nums) {
        HashMap<Integer,Integer> mp=new HashMap<>();
        int degree=0;
        for(int x:nums){
            mp.put(x,mp.getOrDefault(x,0)+1);
            degree=Math.max(degree,mp.get(x));
        }
        int left=0;
        int ans=nums.length;
        HashMap<Integer,Integer> window=new HashMap<>();
        for(int right=0;right<nums.length;right++){
            int x=nums[right];
            window.put(x,window.getOrDefault(x,0)+1);
            while(window.get(x)==degree){
                ans=Math.min(ans,right-left+1);
                int y=nums[left];
                window.put(y,window.get(y)-1);
                left++;
            }
        }
        return ans;
    }
}
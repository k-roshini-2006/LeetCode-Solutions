class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }
        for(int i=0;i<op.length;i++){
            if(mp.containsKey(op[i][0])){
                int idx=mp.get(op[i][0]);
                nums[idx]=op[i][1];
                mp.put(op[i][1],idx);
            }
        }
        return nums;
    }
}
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list=new ArrayList<>();
        backtrack(nums,0,list,new ArrayList<>());
        return list;
    }
    public void backtrack(int[] nums,int index,List<List<Integer>> list,List<Integer> curr){
        list.add(new ArrayList<>(curr));
        for(int i=index;i<nums.length;i++){
            curr.add(nums[i]);
            backtrack(nums,i+1,list,curr);
            curr.remove(curr.size()-1);
        }
    }
}
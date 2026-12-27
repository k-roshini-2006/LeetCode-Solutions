class Solution {
    public int[] findErrorNums(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int n=nums.length;
        int total=0;
        int dup=0;
        for(int x:nums){
            if(set.contains(x)){
                dup=x;
            }
            else{
                set.add(x);
                total+=x;
            }
        }
        int actual=n*(n+1)/2;
        int miss=actual-total;
        return new int[]{dup,miss};
    }
}
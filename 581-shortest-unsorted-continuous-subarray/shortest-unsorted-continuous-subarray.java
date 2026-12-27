class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n=nums.length;
        int[] copy=nums.clone();
        Arrays.sort(copy);
        int first=-1,last=-1;
        for(int i=0;i<n;i++){
            if(copy[i]!=nums[i]){
                if(first==-1){
                    first=i;
                }
                last=i;
            }
        }
        return first==-1 ? 0 : last-first+1;
    }
}
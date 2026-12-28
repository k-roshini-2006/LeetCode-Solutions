class Solution {
    public int longestSubarray(int[] nums, int limit) {
        int n=nums.length;
        Deque<Integer> min=new ArrayDeque<>();
        Deque<Integer> max=new ArrayDeque<>();
        int left=0;
        int maxLen=0;
        for(int right=0;right<n;right++){
            while(!max.isEmpty() && nums[max.peekLast()] <nums[right]){
                max.pollLast();
            }
            max.addLast(right);
            while(!min.isEmpty() && nums[min.peekLast()]>nums[right]){
                min.pollLast();
            }
            min.addLast(right);
            while(!min.isEmpty() && !max.isEmpty() && nums[max.peekFirst()]-nums[min.peekFirst()]>limit){
                if(min.peekFirst()==left){
                    min.pollFirst();
                }
                if(max.peekFirst()==left){
                    max.pollFirst();
                }
                left++;
            }
            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
}
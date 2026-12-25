class Solution {
    public int longestSubarray(int[] nums, int limit){
        Deque<Integer> max=new ArrayDeque<>();
        Deque<Integer> min=new ArrayDeque<>();
        int left=0,maxLen=0;
        for(int right=0;right<nums.length;right++){
            while(!max.isEmpty() && nums[max.peekLast()]<nums[right]){
                max.pollLast();
            }
            max.add(right);
            while(!min.isEmpty() && nums[min.peekLast()]>nums[right]){
                min.pollLast();
            }
            min.add(right);
            while(nums[max.peekFirst()]-nums[min.peekFirst()]>limit){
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
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        Deque<Integer> dq=new ArrayDeque<>();
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            while(!dq.isEmpty() && i-dq.peekFirst()>=k){
                dq.pollFirst();
            }
            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[i]){
                dq.pollLast();
            }
            dq.addLast(i);
            if(!dq.isEmpty() && i>=k-1){
                list.add(nums[dq.peekFirst()]);
            }
            
        }
        int[] ans=list.stream().mapToInt(i->i).toArray();
        return ans;

    }
}
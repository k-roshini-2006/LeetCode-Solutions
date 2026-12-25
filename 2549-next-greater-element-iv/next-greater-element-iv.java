class Solution {
    public int[] secondGreaterElement(int[] nums) {
        int n=nums.length;
        Stack<Integer> st1=new Stack<>();
        Stack<Integer> st2=new Stack<>();
        int[] ans=new int[n];
        Arrays.fill(ans,-1);
        for(int i=0;i<nums.length;i++){
            while(!st2.isEmpty() && nums[st2.peek()]<nums[i]){
                int index=st2.pop();
                ans[index]=nums[i];
            }
            Stack<Integer> temp=new Stack<>();
            while(!st1.isEmpty() && nums[st1.peek()]<nums[i]){
                temp.push(st1.pop());
            }
            while(!temp.isEmpty()){
                st2.push(temp.pop());
            }
            st1.push(i);
        }
        return ans;
    }
}
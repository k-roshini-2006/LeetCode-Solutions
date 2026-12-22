public class Solution {
    public int[] SecondGreaterElement(int[] nums) {
        int n=nums.Length;
        int[] ans=new int[n];
        Array.Fill(ans,-1);
        Stack<int> st1=new Stack<int>();
        Stack<int> st2=new Stack<int>();
        for(int i=0;i<n;i++){
            while(st2.Count>0 && nums[st2.Peek()]<nums[i]){
                int index=st2.Pop();
                ans[index]=nums[i];
            }
            Stack<int> temp=new Stack<int>();
            while(st1.Count>0 && nums[st1.Peek()]<nums[i]){
                temp.Push(st1.Pop());
            }
            while(temp.Count>0){
                st2.Push(temp.Pop());
            }
            st1.Push(i);
        }
        return ans;
    }
}
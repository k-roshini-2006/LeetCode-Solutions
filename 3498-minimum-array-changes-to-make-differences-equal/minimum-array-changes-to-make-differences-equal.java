class Solution {
    public int minChanges(int[] nums, int k) {
        int n=nums.length;
        int[] diff=new int[k+2];
        for(int i=0;i<n/2;i++){
            int a=nums[i];
            int b=nums[n-1-i];
            int d=Math.abs(a-b);
            int max=Math.max(Math.max(a,b),k-Math.min(a,b));
            diff[0]++;
            diff[max+1]++;
            diff[d]--;
            diff[d+1]++;
        }
        int prefix=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<=k;i++){
            prefix+=diff[i];
            min=Math.min(min,prefix);
        }
        return min;
    }
}
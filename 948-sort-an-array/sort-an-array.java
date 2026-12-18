class Solution {
    public int[] sortArray(int[] nums) {
        int n=nums.length;
        heap(nums,n);
        return nums;
    }
    public void heapify(int[] nums,int i,int n){
        int left=2*i+1;
        int right=2*i+2;
        int largest=i;
            if(left<n && nums[left]>=nums[largest]){
                largest=left;
            }
            if(right<n && nums[right]>=nums[largest]){
                largest=right;
            }
        if(largest!=i){
            int temp=nums[i];
            nums[i]=nums[largest];
            nums[largest]=temp;
            heapify(nums,largest,n);
        }
    }
    public void heap(int[] nums,int n){
        for(int i=n/2-1;i>=0;i--){
            heapify(nums,i,n);
        }
        for(int i=n-1;i>=0;i--){
            int temp=nums[0];
            nums[0]=nums[i];
            nums[i]=temp;
            heapify(nums,0,i);
        }
    }
}
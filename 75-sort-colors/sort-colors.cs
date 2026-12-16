public class Solution {
    public void SortColors(int[] nums) {
        int n=nums.Length;
        quickSort(nums,0,n-1);
        // return nums;
    }
    public void quickSort(int[] nums,int low,int high){
        if(low<high){
            int pivot=partition(nums,low,high);
            quickSort(nums,low,pivot-1);
            quickSort(nums,pivot+1,high);
        }
    }
    public int partition(int[] nums,int low,int high){
        int i=low;
        int j=high;
        int pivot=nums[low];
        while(i<j){
            while(i<high && nums[i]<=pivot){
                i++;
            }
            while(nums[j]>pivot){
                j--;
            }
            if(i<j){
                int x=nums[i];
                nums[i]=nums[j];
                nums[j]=x;
            }
        }
        int temp=nums[low];
        nums[low]=nums[j];
        nums[j]=temp;
        return j;
    }
}
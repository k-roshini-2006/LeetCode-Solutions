class Solution {
    public void wiggleSort(int[] nums) {
        int[] arr=nums.clone();
        Arrays.sort(arr);
        int j=nums.length-1;
        for(int i=1;i<nums.length;i+=2){
            nums[i]=arr[j--];
        }
        for(int i=0;i<nums.length;i+=2){
            nums[i]=arr[j--];
        }
    }
}
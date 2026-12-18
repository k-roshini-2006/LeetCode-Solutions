class Solution {
    public int[] sortArray(int[] nums) {
        int n=nums.length;
        merge(nums,0,n-1);
        return nums;
    }
    public void merge(int[] nums,int left,int right){
        if(left<right){
            int mid=left+(right-left)/2;
            merge(nums,left,mid);
            merge(nums,mid+1,right);
            mergeSort(nums,left,mid,right);
        }
    }
    public void mergeSort(int[] nums,int left,int mid,int right){
        int n1=mid-left+1;
        int n2=right-mid;
        int[] leftArr=new int[n1];
        int[] rightArr=new int[n2];
        for(int i=0;i<n1;i++){
            leftArr[i]=nums[left+i];
        }
        for(int j=0;j<n2;j++){
            rightArr[j]=nums[mid+1+j];
        }
        int i=0,j=0,k=left;
        while(i<n1 && j<n2){
            if(i<n1 && leftArr[i]<=rightArr[j]){
                nums[k]=leftArr[i];
                i++;
            }
            else{
                nums[k]=rightArr[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            nums[k]=leftArr[i];
            i++;
            k++;
        }
        while(j<n2){
            nums[k]=rightArr[j];
            j++;
            k++;
        }
    }
}
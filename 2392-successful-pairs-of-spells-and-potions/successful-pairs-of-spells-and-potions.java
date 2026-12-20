class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int n=potions.length;
        int[] count=new int[spells.length];
        for(int i=0;i<spells.length;i++){
            int left=0,right=n-1,index=n;
            while(left<=right){
                int mid=left+(right-left)/2;
                if((long)spells[i]*potions[mid]>=success){
                    index=mid;
                    right=mid-1;
                }
                else{
                    left=mid+1;
                }
            }
            count[i]=n-index;
        }
        return count;
    }
}
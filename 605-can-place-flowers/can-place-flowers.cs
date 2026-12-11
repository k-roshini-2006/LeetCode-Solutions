public class Solution {
    public bool CanPlaceFlowers(int[] flower, int n) {
        int t=flower.Length;
        int count=0;
        for(int i=0;i<t;i++){
            if(flower[i]==0){
                if((i==0 || flower[i-1]==0) && (i==t-1 || flower[i+1]==0)){
                    flower[i]=1;
                    count++;
                }
                if(count==n){
                    return true;
                }
            }
        }
        return count>=n;
    }
}
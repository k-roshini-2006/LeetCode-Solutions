class Solution {
    public int candy(int[] rate) {
        int n=rate.length;
        int[] candy=new int[n];
        Arrays.fill(candy,1);
        for(int i=1;i<n;i++){
            if(rate[i]>rate[i-1]){
                candy[i]=Math.max(candy[i],candy[i-1]+1);
            }
        }
        for(int i=n-2;i>=0;i--){
            if(rate[i]>rate[i+1]){
                candy[i]=Math.max(candy[i],candy[i+1]+1);
            }
        }
        int total=0;
        for(int x:candy){
            total+=x;
        }
        return total;
    }
}
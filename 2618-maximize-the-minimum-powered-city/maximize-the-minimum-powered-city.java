class Solution {
    public long maxPower(int[] station, int r, int k) {
        int n=station.length;
        long[] power=calculatePower(station,r);
        long low=0;
        long high=0;
        for(int i=0;i<n;i++){
            high+=station[i];
        }
        high+=k;
        long ans=0;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(canBuild(power,r,k,mid)){
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans; 
    }
    public long[] calculatePower(int[] station,int r){
        int n=station.length;
        long[] power=new long[n];
        long[] prefix=new long[n+1];
        for(int i=0;i<n;i++){
            prefix[i+1]=prefix[i]+station[i];
        }
        for(int i=0;i<n;i++){
            int left=Math.max(0,i-r);
            int right=Math.min(n-1,i+r);
            power[i]=prefix[right+1]-prefix[left];
        }
        return power;
    }
    public boolean canBuild(long[] power,int r,int k,long target){
        int n=power.length;
        long extra=0;
        long used=0;
        long[] diff=new long[n+1];
        for(int i=0;i<n;i++){
            extra+=diff[i];
            long curr=power[i]+extra;
            if(curr<target){
                long need=target-curr;
                used+=need;
                if(used>k) return false;
                extra+=need;
                int end=Math.min(n-1,i+2*r);
                diff[end+1]-=need;

            }
        }
        return true;
    }
}
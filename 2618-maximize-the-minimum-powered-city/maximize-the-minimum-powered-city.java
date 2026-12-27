class Solution {
    public long maxPower(int[] stations, int r, int k) {
        int n=stations.length;
        long[] power=calculatePower(stations,r);
        long left=0;
        long right=0;
        for(int i=0;i<n;i++){
            right+=power[i];
        }
        right+=k;
        long ans=0;
        while(left<=right){
            long mid=left+(right-left)/2;
            if(canBuild(power,r,k,mid)){
                ans=mid;
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return ans;
    }
    public long[] calculatePower(int[] stations,int r){
        int n=stations.length;
        long[] prefix=new long[n+1];
        long[] power=new long[n];
        for(int i=0;i<n;i++){
            prefix[i+1]=prefix[i]+stations[i];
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
        long[] diff=new long[n+1];
        long used=0;
        long extra=0;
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
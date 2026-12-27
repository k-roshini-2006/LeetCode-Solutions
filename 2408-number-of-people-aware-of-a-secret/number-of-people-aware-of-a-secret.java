class Solution {
    private static final long MOD =1_000_000_007L;
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        Queue<long[]> q=new LinkedList<>();
        q.add(new long[]{1,1});
        long sharing=0;
        for(long day=2;day<=n;day++){
            while(!q.isEmpty() && q.peek()[0]+forget==day){
                sharing=(sharing-q.poll()[1]+MOD)%MOD;
            }
            for(long[] p:q){
                if(p[0]+delay==day){
                    sharing=(sharing+p[1])%MOD;
                }
            }
            if(sharing>0){
                q.add(new long[]{day,sharing});
            }
        }
        long ans=0;
        for(long[] p:q){
            ans=(ans+p[1])%MOD;
        }
        return (int)ans;
    }
}
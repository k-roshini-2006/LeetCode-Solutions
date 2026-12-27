class Solution {
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        int MOD = (int)1e9+7;
        Queue<int[]> q=new LinkedList<>();
        int sharing=0;
        q.add(new int[]{1,1});
        for(int day=0;day<=n;day++){
            while(!q.isEmpty() && q.peek()[0]+forget==day){
                sharing=(sharing-q.poll()[1] + MOD ) % MOD;
            }
            for(int[] p : q){
                if(p[0]+delay==day){
                    sharing = (sharing + p[1]) % MOD;
                }
            }
            if(sharing>0){
                q.add(new int[]{day,sharing});
            }
        }
        int ans=0;
        for(int[] p : q){
            ans = (ans+p[1]) % MOD;
        }
        return ans;
    }
}
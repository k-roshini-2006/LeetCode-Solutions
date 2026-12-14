class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        HashSet<String> set=new HashSet<>();
        for(int[] q:queens){
            set.add(q[0]+","+q[1]);
        }
        List<List<Integer>> list=new ArrayList<>();
        int[][] dir={
            {-1,-1},{-1,1},{1,-1},{1,1},
            {0,-1},{-1,0},{0,1},{1,0}
        };
        for(int[] d:dir){
            int row=d[0]+king[0];
            int col=d[1]+king[1];
            while(row>=0 && row<8 && col>=0 && col<8){
                String pos=row+","+col;
                if(set.contains(pos)){
                    list.add(new ArrayList<>(Arrays.asList(row,col)));
                    break;
                }
                row+=d[0];
                col+=d[1];
            }
        }
        return list;
    }
}
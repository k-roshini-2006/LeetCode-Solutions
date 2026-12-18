class Solution {
    public int[][] sortMatrix(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        for(int row=0;row<m;row++){
            sort(grid,row,0,m,n,false);
        }
        for(int col=1;col<n;col++){
            sort(grid,0,col,n,m,true);
        }
        return grid;
    }
    public void sort(int[][] grid,int row,int col,int m,int n,boolean ascending){
        List<Integer> list=new ArrayList<>();
        int i=row,j=col,k=0;
        while(i<m && j<n){
            list.add(grid[i][j]);
            k++;
            i++;
            j++;
        }
        list.sort( ascending ? Comparator.naturalOrder() : Comparator.reverseOrder());
        i=row;
        j=col;
        k=0;
        while(i<m &&j<n){
            grid[i][j]=list.get(k++);
            i++;
            j++;
        }
    }
}
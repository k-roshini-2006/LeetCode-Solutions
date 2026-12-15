class Solution {
    public int[][] diagonalSort(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;
        for(int col=0;col<m;col++){
            sort(mat,0,col,m,n);
        }
        for(int row=0;row<n;row++){
            sort(mat,row,0,m,n);
        }
        return mat;
    }
    public void sort(int[][] mat,int row,int col,int m,int n){
        int[] result=new int[Math.min(n-row,m-col)];
        int k=0;
        int i=row;
        int j=col;
        while(i<n && j<m){
            result[k++]=mat[i][j];
            i++;
            j++;
        }
        k=0;
        i=row;
        j=col;
        Arrays.sort(result);
        while(i<n && j<m){
            mat[i][j]=result[k++];
            i++;
            j++;
        }
    }
}




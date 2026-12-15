public class Solution {
    public int[][] DiagonalSort(int[][] mat) {
        int m=mat.Length;
        int n=mat[0].Length;
       for(int col=0;col<n;col++){
          sort(mat,0,col,m,n);
       }
       for(int row=1;row<m;row++){
          sort(mat,row,0,m,n);
       }
       return mat;
    }
    public void sort(int[][] mat,int row,int col,int m,int n){
        int[] result=new int[Math.Min(m-row,n-col)];
        int i=row;
        int j=col;
        int k=0;
        while(i<m && j<n){
            result[k++]=mat[i][j];
            i++;
            j++;
        }
        i=row;
        j=col;
        k=0;
        Array.Sort(result);
        while(i<m && j<n){
            mat[i][j]=result[k++];
            i++;
            j++;
        }
    }
}
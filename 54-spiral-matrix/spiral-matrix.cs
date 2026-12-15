public class Solution {
    public IList<int> SpiralOrder(int[][] matrix) {
        int m=matrix.Length;
        int n=matrix[0].Length;
        int top=0;
        int bottom=m-1;
        int left=0;
        int right=n-1;
        IList<int> list=new List<int>();
        while(left<=right && top<=bottom){
            for(int i=left;i<=right;i++){
                list.Add(matrix[top][i]);
            }
            top++;
            for(int j=top;j<=bottom;j++){
                list.Add(matrix[j][right]);
            }
            right--;
            if(top<=bottom){
                for(int k=right;k>=left;k--){
                    list.Add(matrix[bottom][k]);
                }
                bottom--;
            }
            if(left<=right){
                for(int l=bottom;l>=top;l--){
                    list.Add(matrix[l][left]);
                }
                left++;
            }
        }
        return list;
    }
}
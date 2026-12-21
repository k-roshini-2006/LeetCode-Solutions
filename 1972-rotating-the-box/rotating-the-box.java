class Solution {
    public char[][] rotateTheBox(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        for(int i=0;i<m;i++){
            int empty=n-1;
            for(int j=n-1;j>=0;j--){
                if(grid[i][j]=='*'){
                    empty=j-1;
                }
                else if(grid[i][j]=='#'){
                    grid[i][j]='.';
                    grid[i][empty]='#';
                    empty--;
                }
            }
        }
        char[][] result=new char[n][m];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                result[j][m-1-i]=grid[i][j];
            }
        }
        return result;
        
    }
}
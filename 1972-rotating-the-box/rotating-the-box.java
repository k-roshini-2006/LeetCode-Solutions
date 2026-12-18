class Solution {
    public char[][] rotateTheBox(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            int empty=n-1;
            for(int j=n-1;j>=0;j--){
                if(board[i][j]=='*'){
                    empty=j-1;
                }
                else if(board[i][j]=='#'){
                    board[i][j]='.';
                    board[i][empty]='#';
                    empty--;
                }
            }
        }
        char[][] result=new char[n][m];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                result[j][m-1-i]=board[i][j];
            }
        }
        return result;
    }
}
public class Solution {
    public int TotalNQueens(int n) {
        char[][] board=new char[n][];
        for(int i=0;i<n;i++){
            board[i]=new char[n];
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        return backtrack(board,0);
    }
    public bool isSafe(char[][] board,int row,int col){
        for(int r=0;r<row;r++){
            if(board[r][col]=='Q'){
                return false;
            }
        }
        int i=row-1;
        int j=col-1;
        while(i>=0 && j>=0){
            if(board[i][j]=='Q'){
                return false;
            }
            i--;
            j--;
        }
        i=row-1;
        j=col+1;
        while(i>=0 && j<board.Length){
            if(board[i][j]=='Q'){
                return false;
            }
            i--;
            j++;
        }
        return true;
    }
    public int backtrack(char[][] board,int row){
        int count=0;
        if(row==board.Length){
            return 1;
        }
        for(int col=0;col<board.Length;col++){
            if(isSafe(board,row,col)){
                board[row][col]='Q';
                count+=backtrack(board,row+1);
                board[row][col]='.';
            }
        }
        return count;
    }
}


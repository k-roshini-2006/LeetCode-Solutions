public class Solution {
    public bool IsValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            HashSet<int> set=new HashSet<int>();
            for(int j=0;j<9;j++){
                if(board[i][j]=='.') continue;
                if(set.Contains(board[i][j])) return false;
                set.Add(board[i][j]);
            }
        }
        for(int i=0;i<9;i++){
            HashSet<int> set=new HashSet<int>();
            for(int j=0;j<9;j++){
                if(board[j][i]=='.') continue;
                if(set.Contains(board[j][i])) return false;
                set.Add(board[j][i]);
            }
        }
        for(int row=0;row<9;row+=3){
            for(int col=0;col<9;col+=3){
                HashSet<int> set=new HashSet<int>();
                for(int i=row;i<row+3;i++){
                    for(int j=col;j<col+3;j++){
                        if(board[i][j]=='.') continue;
                        if(set.Contains(board[i][j])) return false;
                        set.Add(board[i][j]);
                    }
                }
            }
        }
        return true;
    }
}
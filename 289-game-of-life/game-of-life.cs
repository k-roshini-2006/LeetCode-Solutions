public class Solution {
    public void GameOfLife(int[][] board) {
        int m=board.Length;
        int n=board[0].Length;
        int[,] dir={{-1,-1},{-1,0},{0,-1},{1,1},{0,1},{1,0},{1,-1},{-1,1}};
        int[,] next=new int[m,n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int life=0;
                for(int k=0;k<8;k++){
                    int nr=dir[k,0]+i;
                    int nc=dir[k,1]+j;
                    if(nr>=0 && nr<m && nc>=0 && nc<n){
                        if(board[nr][nc]==1){
                            life++;
                        }
                    }
                }
                if(board[i][j]==1){
                    if(life<2){
                        next[i,j]=0;
                    }
                    else if(life==2 || life==3){
                        next[i,j]=1;
                    }
                    else{
                        next[i,j]=0;
                    }
                }
                else{
                    if(life==3){
                        next[i,j]=1;
                    }
                    else{
                        next[i,j]=0;
                    }
                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                board[i][j]=next[i,j];
            }
        }
    }
}
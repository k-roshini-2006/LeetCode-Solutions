class Solution {
public:
    vector<vector<int>> diagonalSort(vector<vector<int>>& mat) {
        int m=mat.size();
        int n=mat[0].size();
        for(int col=0;col<n;col++){
            Sorted(mat,0,col,m,n);
        }
        for(int row=1;row<m;row++){
            Sorted(mat,row,0,m,n);
        }
        return mat;
    }
    void Sorted(vector<vector<int>>& mat,int row,int col,int m,int n){
        vector<int> result(min(m-row,n-col));
        int i=row;
        int j=col;
        int k=0;
        while(i<m && j<n){
            result[k++]=mat[i][j];
            i++;
            j++;
        }
        sort(result.begin(),result.end());
        i=row;
        j=col;
        k=0;
        while(i<m && j<n){
            mat[i][j]=result[k++];
            i++;
            j++;
        }
    }
};
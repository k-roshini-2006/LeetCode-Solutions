class Solution {
public:
    vector<vector<int>> sortMatrix(vector<vector<int>>& grid) {
        int n=grid.size();
        for(int row=0;row<n;row++){
            Sorted(grid,row,0,n,false);
        }
        for(int col=1;col<n;col++){
            Sorted(grid,0,col,n,true);
        }
        return grid;
    }
    void Sorted(vector<vector<int>>& grid,int row,int col,int n,bool ascending){
        vector<int> list;
        int i=row;
        int j=col;
        int k=0;
        while(i<n && j<n){
            list.push_back(grid[i][j]);
            k++;
            i++;
            j++;
        }
        if(ascending) sort(list.begin(),list.end());
        else sort(list.begin(),list.end(),greater<int>());
        i=row;
        j=col;
        k=0;
        while(i<n && j<n){
            grid[i][j]=list[k++];
            i++;
            j++;
        }
    }
};
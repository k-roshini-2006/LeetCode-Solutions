class Solution {
public:
    vector<int> successfulPairs(vector<int>& spells, vector<int>& potions, long long success) {
        sort(potions.begin(),potions.end());
        vector<int> result(spells.size());
        int n=potions.size();
        for(int i=0;i<spells.size();i++){
            int left=0;
            int right=n-1;
            int index=n;
            while(left<=right){
                int mid=left+(right-left)/2;
                if((long)spells[i]*potions[mid] >= success){
                    index=mid;
                    right=mid-1;
                }
                else{
                    left=mid+1;
                }
            }
            result[i]=n-index;
        }   
        return result;
    }
};
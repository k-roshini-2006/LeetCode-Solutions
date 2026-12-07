class Solution {
public:
    int minimumBuckets(string hamster) {
        int count=0;
        for(int i=0;i<hamster.length();i++){
            if(hamster[i]!='H'){
                continue;
            }
            if(i<hamster.length()-1 && hamster[i+1]=='.'){
                count++;
                i+=2;
            }
            else if(i>=1 && hamster[i-1]=='.'){
                count++;
            }
            else{
                return -1;
            }
        }
        return count;
    }
};
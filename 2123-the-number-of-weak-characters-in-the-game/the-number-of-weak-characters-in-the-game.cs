public class Solution {
    public int NumberOfWeakCharacters(int[][] properties) {
        Array.Sort(properties,(a,b)=>{
            if(a[0]==b[0]){
                return a[1].CompareTo(b[1]);
            }
            return b[0].CompareTo(a[0]);
        });
        int maxDefense=0,count=0;
        for(int i=0;i<properties.Length;i++){
            if(properties[i][1]<maxDefense){
                count++;
            }
            else{
                maxDefense=properties[i][1];
            }
        }
        return count;
    }
}
class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        if(n<=1){
            return 0;
        }
        char[] ch=s.toCharArray();
        for(int i=0;i<n;i++){
            if(i!=n-1 && ch[i]==ch[n-i-1]){
                return i;
            }
        }
        return -1;
    }
}
class Solution {
    public String compressedString(String word) {
        StringBuilder sb=new StringBuilder();
        int i=0,j=0;
        int n=word.length();
        while(j<n){
            int count=0;
            while(j<n && word.charAt(i)==word.charAt(j) && count<9){
                count++;
                j++;
            }
            sb.append(count).append(word.charAt(i));
            i=j;
        }
        return sb.toString();
    }
}
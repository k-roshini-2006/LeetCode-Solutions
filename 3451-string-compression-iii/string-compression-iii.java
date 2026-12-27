class Solution {
    public String compressedString(String word) {
        int n=word.length();
        StringBuilder sb=new StringBuilder();
        int count=0,i=0,j=0;
        while(i<n){
            count=0;
            while(i<n && word.charAt(i)==word.charAt(j) && count<9){
                i++;
                count++;
            }
            sb.append(count).append(word.charAt(j));
            j=i;
        }
        return sb.toString();
    }
}
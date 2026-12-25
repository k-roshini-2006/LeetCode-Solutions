class Solution {
    public String compressedString(String word) {
        int n=word.length();
        StringBuilder sb=new StringBuilder();
        int i=0;
        int j=0;
        while(i<n){
            int count=0;
            while(i<n && word.charAt(i)==word.charAt(j) && count<9){
                count++;
                i++;
            }
            sb.append(count).append(word.charAt(j));
            j=i;
        }
        return sb.toString();
    }
}
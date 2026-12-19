class Solution {
    public int maxVowels(String s, int k) {
        int n=s.length();
        int left=0;
        int count=0;
        int max=Integer.MIN_VALUE;
        for(int right=0;right<s.length();right++){
            if(isVowel(s.charAt(right))){
                count++;
            }
            if(right-left+1==k){
                max=Math.max(max,count);
                if(isVowel(s.charAt(left))){
                    count--;
                }
                left++;
            }
        }
        return max;
    }
    public boolean isVowel(char ch){
        return "AEIOUaeiou".indexOf(ch)!=-1;
    }
}
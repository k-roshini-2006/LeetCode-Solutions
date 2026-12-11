class Solution {
    public String reverseVowels(String s) {
        List<Character> vowel=new ArrayList<>();
        char[] ch=s.toCharArray();
        for(char c:ch){
            if(isVowel(c)){
                vowel.add(c);
            }
        }
        int j=0;
        Collections.reverse(vowel);
        for(int i=0;i<ch.length;i++){
            if(isVowel(ch[i])){
                ch[i]=vowel.get(j);
                j++;
            }
        }
        return new String(ch);
    }
    public boolean isVowel(char ch){
        return "AEIOUaeiou".indexOf(ch)!= -1;
    }
}
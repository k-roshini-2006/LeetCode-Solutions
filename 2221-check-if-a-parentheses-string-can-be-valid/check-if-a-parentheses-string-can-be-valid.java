class Solution {
    public boolean canBeValid(String s, String locked) {
        if(s.length()%2!=0) return false;
        int open=0;
        for(int i=0;i<s.length();i++){
            char ch1=locked.charAt(i),ch2=s.charAt(i);
            if(ch1=='0' || ch2=='(') open++;
            else open--;
            if(open<0) return false;
        }
        int close=0;
        for(int i=s.length()-1;i>=0;i--){
            char ch1=locked.charAt(i),ch2=s.charAt(i);
            if(ch1=='0' ||ch2==')') close++;
            else close--;
            if(close<0) return false;
        }
        return true;
    }
}
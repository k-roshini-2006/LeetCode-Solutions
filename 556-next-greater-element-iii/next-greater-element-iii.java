class Solution {
    public int nextGreaterElement(int n) {
        char[] ch=String.valueOf(n).toCharArray();
        int i=ch.length-2;
        while(i>=0 && ch[i]>=ch[i+1]){
            i--;
        }
        if(i<0) return -1;
        int j=ch.length-1;
        while(ch[j]<=ch[i]){
            j--;
        }
        char temp=ch[i];
        ch[i]=ch[j];
        ch[j]=temp;
        int left=i+1,right=ch.length-1;
        while(left<right){
            temp=ch[left];
            ch[left]=ch[right];
            ch[right]=temp;
            left++;
            right--;
        }
        long ans=Long.parseLong(new String(ch));
        return ans>Integer.MAX_VALUE ? -1 : (int) ans;
    }

}
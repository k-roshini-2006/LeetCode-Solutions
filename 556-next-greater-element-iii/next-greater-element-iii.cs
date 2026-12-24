public class Solution {
    public int NextGreaterElement(int n) {
     char[] ch=n.ToString().ToCharArray();
     int i=ch.Length-2;
     while(i>=0 && ch[i]>=ch[i+1]){
        i--;
     }
     int j=ch.Length-1;
     if(i<0) return -1;
     while(ch[j]<=ch[i]){
        j--;
     }
     char temp=ch[i];
     ch[i]=ch[j];
     ch[j]=temp;
     int left=i+1,right=ch.Length-1;
     while(left<right){
        temp=ch[left];
        ch[left]=ch[right];
        ch[right]=temp;
        left++;
        right--;
     }
     long ans=long.Parse(new string(ch));
     return ans>int.MaxValue ? -1 : (int)ans;
    }
}
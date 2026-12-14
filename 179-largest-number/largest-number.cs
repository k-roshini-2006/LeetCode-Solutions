public class Solution {
    public string LargestNumber(int[] nums) {
        int n=nums.Length;
        string[] str=new string[n];
        for(int i=0;i<n;i++){
            str[i]=nums[i].ToString();
        }
        Array.Sort(str,(a,b)=>
            string.Compare(b+a,a+b,StringComparison.Ordinal));
        if(str[0]=="0") return "0";
        StringBuilder sb=new StringBuilder();
        foreach(string x in str){
            sb.Append(x);
        }
        return sb.ToString();
    }
}
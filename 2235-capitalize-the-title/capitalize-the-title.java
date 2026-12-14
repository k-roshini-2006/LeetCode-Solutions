class Solution {
    public String capitalizeTitle(String title) {
        title=title.trim().toLowerCase();
        String[] str=title.split("\\s+");
        for(int i=0;i<str.length;i++){
            if(str[i].length()>2){
                str[i]=str[i].substring(0,1).toUpperCase()+str[i].substring(1).toLowerCase();
            }
        }
        String ans=String.join(" ",str);
        return ans;

    }
}
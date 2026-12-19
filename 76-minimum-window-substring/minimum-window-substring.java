class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> mp=new HashMap<>();
        for(char ch:t.toCharArray()){
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }
        int left=0;
        int start=0;
        int min=Integer.MAX_VALUE;
        int count=t.length();
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(mp.containsKey(ch)){
                if(mp.get(ch)>0){
                    count--;
                }
                mp.put(ch,mp.get(ch)-1);
            }
            while(count==0){
                if(right-left+1<min){
                    min=right-left+1;
                    start=left;
                }
                char remove=s.charAt(left);
                if(mp.containsKey(remove)){
                    mp.put(remove,mp.get(remove)+1);
                    if(mp.get(remove)>0){
                        count++;
                    }
                }
                left++;
            }
        }
        return min==Integer.MAX_VALUE ? "" :s.substring(start,start+min);
    }
}
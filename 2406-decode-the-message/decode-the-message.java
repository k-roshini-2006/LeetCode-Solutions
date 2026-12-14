class Solution {
    public String decodeMessage(String key, String message) {
        HashMap<Character,Character> mp=new HashMap<>();
        String s=key.replaceAll(" ","");
        char ch='a';
        for(int i=0;i<s.length();i++){
            if(!mp.containsKey(s.charAt(i))){
                mp.put(s.charAt(i),ch++);
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<message.length();i++){
            if(mp.containsKey(message.charAt(i))){
                sb.append(mp.get(message.charAt(i)));
            }
            else{
                sb.append(message.charAt(i));
            }
        }
        return sb.toString();
    }
}
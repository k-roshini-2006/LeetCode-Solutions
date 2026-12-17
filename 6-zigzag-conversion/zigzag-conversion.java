class Solution {
    public String convert(String s, int numRows) {
        List<String> list=new ArrayList<>();
        if(numRows>=s.length() || numRows==1){
            return s;
        }
        for(int i=0;i<numRows;i++){
            list.add("");
        }
        boolean down=true;
        int row=0;
        for(int i=0;i<s.length();i++){
            list.set(row,list.get(row)+s.charAt(i));
            if(row==numRows-1){
                down=false;
            }
            if(row==0){
                down=true;
            }
            if(down){
                row++;
            }
            else{
                row--;
            }
        }
        StringBuilder sb=new StringBuilder();
        for(String a:list){
            sb.append(a);
        }
        return sb.toString();
    }
}
public class Solution {
    public string Convert(string s, int numRows) {
        if(numRows==1 ||s.Length<=numRows){
            return s;
        }
        IList<string> list=new List<string>();
        for(int i=0;i<numRows;i++){
            list.Add("");
        }
        int row=0;
        bool down=true;
        for(int i=0;i<s.Length;i++){
            list[row]=list[row]+s[i];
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
        foreach(string x in list){
            sb.Append(x);
        }
        return sb.ToString();
    }
}
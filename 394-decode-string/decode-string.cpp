class Solution {
public:
    string decodeString(string s) {
        stack<int> count;
        stack<string> str;
        string curr="";
        int num=0;
        for(char ch:s){
            if(isdigit(ch)){
                num=num*10+(ch-'0');
            }
            else if(ch=='['){
                count.push(num);
                str.push(curr);
                num=0;
                curr="";
            }
            else if(ch==']'){
                int c=count.top();
                count.pop();
                string prev=str.top();
                str.pop();
                for(int i=0;i<c;i++){
                    prev+=curr;
                }
                curr=prev;
            }
            else{
                curr+=ch;
            }
        }
        return curr;
    }
};
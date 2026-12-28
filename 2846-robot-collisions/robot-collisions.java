class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n=positions.length;
        Integer[] index=new Integer[n];
        for(int i=0;i<n;i++){
            index[i]=i;
        }
        Arrays.sort(index,(a,b)->Integer.compare(positions[a],positions[b]));
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            int curr=index[i];
            if(directions.charAt(curr)=='R') st.push(curr);
            else{
                while(!st.isEmpty() && healths[curr]>0){
                    int prev=st.peek();
                    if(healths[prev]>healths[curr]){
                        healths[prev]--;
                        healths[curr]=0;
                    }
                    else if(healths[curr]>healths[prev]){
                        healths[curr]--;
                        healths[prev]=0;
                        st.pop();
                    }
                    else{
                        healths[curr]=0;
                        healths[prev]=0;
                        st.pop();
                    }
                }
            }
        }
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(healths[i]>0){
                list.add(healths[i]);
            }
        }
        return list;
        
    }
}
class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] health, String directions) {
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
                while(!st.isEmpty() && health[curr]>0){
                    int prev=st.peek();
                    if(health[curr]>health[prev]){
                        health[curr]--;
                        health[prev]=0;
                        st.pop();
                    }
                    else if(health[curr]<health[prev]){
                        health[curr]=0;
                        health[prev]--;
                    }
                    else{
                        health[curr]=0;
                        health[prev]=0;
                        st.pop();
                    }
                }
            }
        }
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(health[i]>0){
                list.add(health[i]);
            }
        }
        return list;
    }
}
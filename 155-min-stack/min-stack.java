class MinStack {
    Stack<Integer> st;
    Stack<Integer> mst;
    public MinStack() {
        st=new Stack<>();
        mst=new Stack<>();
    }
    
    public void push(int val) {
        st.push(val);
        if(mst.isEmpty()) mst.push(val);
        else mst.push(Math.min(mst.peek(),val));
    }
    
    public void pop() {
       if(!st.isEmpty()) st.pop();
       if(!mst.isEmpty()) mst.pop();
    }
    
    public int top() {
        return st.isEmpty() ?-1 : st.peek();
    }
    
    public int getMin() {
        return mst.isEmpty() ? -1 :mst.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
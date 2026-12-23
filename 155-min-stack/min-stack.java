class MinStack {
    Stack<Integer> st;
    Stack<Integer> min;
    public MinStack() {
        st=new Stack<>();
        min=new Stack<>();
    }
    
    public void push(int val) {
        st.push(val);
        if(min.isEmpty()) min.push(val);
        else min.push(Math.min(val,min.peek()));
    }
    
    public void pop() {
        if(!st.isEmpty()) st.pop();
        if(!min.isEmpty()) min.pop();
    }
    
    public int top() {
       return st.isEmpty() ? -1 : st.peek();
    }
    
    public int getMin() {
        return min.isEmpty() ? -1 : min.peek();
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
class MinStack {

    Stack<int[]> st;

    public MinStack() {
        st = new Stack<>();
    }
    
    public void push(int val) {
        int min = this.getMin();
        st.push(new int[]{val, Math.min(min, val)});
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
        return st.peek()[0];
    }
    
    public int getMin() {
        if(st.isEmpty()) return Integer.MAX_VALUE;
        return st.peek()[1];
    }
}

class MinStack {
    Stack<Integer> a = new Stack<>();
    Stack<Integer> amin = new Stack<>();
    
    public MinStack() {
    
    }
    
    public void push(int val) {
        a.push(val);
        if (amin.isEmpty() == true) {
            amin.push(val);
        } else if (val <= amin.peek()) {
            amin.push(val);
        } else {
            amin.push(amin.peek());
        }
    }
    
    public void pop() {
        a.pop();
        amin.pop();
    }
    
    public int top() {
        return a.peek();
    }
    
    public int getMin() {
        return amin.peek();
    }
}

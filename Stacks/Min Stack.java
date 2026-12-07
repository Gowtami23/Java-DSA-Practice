class MinStack {
    Stack<Integer> s = new Stack<>();
    Stack<Integer> minStack = new Stack<>();
  
    
    public void push(int value) {
        s.push(value);
        if(minStack.isEmpty() || value<=minStack.peek()){
            minStack.push(value);
        }
    }
    
    public void pop() {
        if(s.peek().equals(minStack.peek())){
            minStack.pop();
        }
        s.pop();
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}



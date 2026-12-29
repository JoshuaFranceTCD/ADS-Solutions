class MinStack {

    Stack<Integer> stack;
    PriorityQueue<Integer> pq;

    public MinStack() {
        this.stack = new Stack<>();
        this.pq = new PriorityQueue<>();
        
    }
    
    public void push(int val) {
        this.stack.push(val);
        this.pq.add(val);
        
    }
    
    public void pop() {
        int v = stack.pop();
        pq.remove(v);


        
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return pq.peek();
        
    }
}

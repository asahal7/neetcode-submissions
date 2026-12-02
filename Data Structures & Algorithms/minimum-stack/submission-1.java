class MinStack {
    private Deque<Integer> stack;
    private Deque<Integer> mins;     // mins.peek() is the smallest value currently in the stack

    public MinStack() {
        stack = new ArrayDeque<>();
        mins = new ArrayDeque<>();
    }

    public void push(int val) {
        stack.push(val);
        if (mins.isEmpty()) {
            mins.push(val);
        } else {
            mins.push(Math.min(val, mins.peek()));   // smaller of the new value and the old min
        }
    }

    public void pop() {
        stack.pop();
        mins.pop();                                  // both stacks always have the same size
    }

    public int top() {
        return stack.peek();                         // peek looks, it doesn't remove
    }

    public int getMin() {
        return mins.peek();
    }
}
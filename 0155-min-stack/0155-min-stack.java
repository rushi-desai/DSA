class MinStack {

    Stack<Long> st = new Stack<>();
    long min;

    public MinStack() {
    }

    public void push(int val) {

        if (st.isEmpty()) {
            min = val;
            st.push((long) val);
        }
        else if (val > min) {
            st.push((long) val);
        }
        else {
            st.push(2L * val - min);
            min = val;
        }
    }

    public void pop() {

        long x = st.peek();

        if (x < min) {
            min = 2 * min - x;
        }

        st.pop();
    }

    public int top() {

        long x = st.peek();

        if (x < min) {
            return (int) min;
        }

        return (int) x;
    }

    public int getMin() {
        return (int) min;
    }
}
package stack;

import java.util.Stack;

public class Min_Stack {
    private Stack<Integer> st;
    private Stack<Integer> min;

    public Min_Stack() {
        st = new Stack<>();
        min = new Stack<>();
    }

    public void push(int val) {
        st.push(val);
        if (min.isEmpty() || val <= min.peek()) {
            min.push(val);
        }
    }

    public void pop() {
        if (st.isEmpty()) {
            System.out.println("Stack is empty, cannot pop");
            return;
        }
        int ele1 = st.pop();
        if (ele1 == min.peek()) {
            min.pop();
        }
    }

    public int top() {
        if (st.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return st.peek();
    }

    public int getMin() {
        if (min.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return min.peek();
    }

    public static void main(String[] args) {
        Min_Stack obj = new Min_Stack();
        obj.push(5);
        obj.push(3);
        obj.push(7);
        obj.push(2);

        System.out.println("Top: " + obj.top());
        System.out.println("Min: " + obj.getMin());

        obj.pop();
        System.out.println("Top after pop: " + obj.top());
        System.out.println("Min after pop: " + obj.getMin());
    }
}

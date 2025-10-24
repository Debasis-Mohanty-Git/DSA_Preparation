package stack;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class MyQueue {
    private Stack<Integer> main=new Stack<>();
    private Stack<Integer> helper=new Stack<>();

    public void push(int x) {
        while(main.size()>0){
            helper.push(main.pop());
        }
        main.add(x);
        while(helper.size()>0){
            main.push(helper.pop());
        }
    }

    public int pop() {
        return main.pop();
    }

    public int peek() {
        return main.peek();
    }

    public boolean empty() {
        if (main.size() == 0) {
            return true;
        }else{
            return false;
        }
    }
}
public class Implements_Queue_Using_Stack {
    public static void main(String[] args) {
        MyQueue queue=new MyQueue();
        queue.push(10);
        queue.push(20);
        queue.push(30);

        System.out.println("Top of the queue"+queue.peek());
        System.out.println("Pop of the queue"+queue.pop());
        System.out.println("Peek element"+queue.peek());
        System.out.println(queue.empty());

    }
}

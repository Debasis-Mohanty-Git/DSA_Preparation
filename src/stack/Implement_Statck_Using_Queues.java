package stack;

import java.util.LinkedList;
import java.util.Queue;

class MyStack {
    private Queue<Integer> main = new LinkedList<>();
    private Queue<Integer> helper = new LinkedList<>();

    public void push(int x) {
       while(main.size()>0){
           helper.add(main.remove());
       }
       main.add(x);
       while(helper.size()>0){
            main.add(helper.remove());
        }
    }

    public int pop() {
       return main.remove();
    }

    public int top() {
        return main.peek();
    }

    public boolean empty() {
       if(main.size()==0){
           return true;
       }else{
           return false;
       }
    }
}

public class Implement_Statck_Using_Queues {
    public static void main(String[] args) {
        MyStack stack = new MyStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top of the stack"+stack.top());
        System.out.println("Pop of the stack"+stack.pop());
        System.out.println("Pop element"+stack.top());
        System.out.println(stack.empty());
    }
}

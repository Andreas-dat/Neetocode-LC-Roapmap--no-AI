package Stack;

import java.util.*;

public class MinStack {
     Stack<Integer> stack;
     Stack<Integer> sortedStack;



    public MinStack() {
        this.stack = new Stack<>();
        this.sortedStack = new Stack<>();
    }


    public void push(int value) {
        this.stack.push(value);
        if(sortedStack.isEmpty()) {
           sortedStack.push(value);
           return;
        }
        if(sortedStack.getLast() < value) {
            sortedStack.add(sortedStack.getLast());
        } else {
            sortedStack.add(value);
        }
    }

    public void pop() {
       this.stack.pop();
       sortedStack.pop();

    }

    public int top() {
            return this.stack.getLast();
    }

    public int getMin() {
        return sortedStack.getLast();
    }

}
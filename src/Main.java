import ArraysAndHashing.*;
import Stack.*;

void main() {
    MinStack ms = new MinStack();


    ms.push(-2);
    ms.push(0);
    ms.push(-3);
    ms.push(-9);

    ms.pop();
    int min = ms.getMin();

    ms.pop();

    System.out.println(min);




}

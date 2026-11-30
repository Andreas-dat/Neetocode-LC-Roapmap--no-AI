package Stack;

import java.util.Objects;
import java.util.Stack;

public class DailyTemperatures {
        public int[] dailyTemperatures(int[] temps) {
            int[] array = new int[temps.length];
            Stack<Integer> stack = new Stack<>();
            for (int i = 0; i < temps.length; i++) {
                while (!stack.isEmpty() && temps[stack.peek()] < temps[i]) {
                    array[stack.peek()] = i - stack.pop();
                }
                stack.push(i);
            }

            return array;
        }
    }

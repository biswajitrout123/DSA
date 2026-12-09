package Queue_Qs;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class queue_reverse {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Stack<Integer> st = new Stack<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);

        // Step 1: Move all Queue elements into Stack
        while (!q.isEmpty()) {
            st.push(q.poll());
        }

        // Step 2: Move all Stack elements back into Queue
        while (!st.isEmpty()) {
            q.offer(st.pop());
        }

        System.out.println(q);
    }
}
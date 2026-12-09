package Queue_Qs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * reverse_k_element
 */
public class reverse_k_element {

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(3);
        q.offer(7);
        q.offer(10);
        q.offer(13);
        q.offer(8);
        q.offer(5);
        q.offer(4);

        int n = q.size();

        Stack<Integer> st = new Stack<>();

        int k = 4;

        // Step 1: Push first k elements into Stack
        for (int i = 0; i < k; i++) {
            st.push(q.poll());
        }

        // Step 2: Pop elements back into Queue
        while (!st.isEmpty()) {
            q.offer(st.pop());
        }

        // Step 3: Move remaining n-k elements to the back
        for (int i = 0; i < n - k; i++) {
            q.offer(q.poll());
        }

        System.out.println(q);
    }
}

package Queue_Qs;

import java.util.LinkedList;
import java.util.Queue;

public class print_all_number_of_every_window_size_k {
    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.offer(3);
        q.offer(6);
        q.offer(2);
        q.offer(7);
        q.offer(8);
        q.offer(11);

        int k = 4;
        int s = q.size();

        // Store original elements
        Integer[] arr = q.toArray(new Integer[0]);

        // Create first window of size k
        Queue<Integer> temp = new LinkedList<>();

        for (int i = 0; i < k; i++) {
            temp.offer(arr[i]);
        }

        // Print every window
        for (int i = 0; i <= s - k; i++) {

            System.out.println(temp);

            if (i < s - k) {
                temp.poll();
                temp.offer(arr[i + k]);
            }
        }
    }
}

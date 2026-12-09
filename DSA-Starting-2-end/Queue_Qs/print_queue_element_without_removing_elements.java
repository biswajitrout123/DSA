package Queue_Qs;

import java.util.LinkedList;
import java.util.Queue;

public class print_queue_element_without_removing_elements {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(2);
        q.offer(4);
        q.offer(6);
        q.offer(3);
        q.offer(5);

        int size = q.size();
        for(int i = 0; i < size; i++) {
            int element = q.poll();
            System.out.println(element);
            q.offer(element);
        }
        System.out.println(q + " ");
    }
}

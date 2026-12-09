package Queue_Qs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * print_All_Element_Finally_Queue_has_Element
 */
public class print_All_Element_Finally_Queue_has_Element {

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(2);
        q.offer(4);
        q.offer(6);
        q.offer(3);
        q.offer(5);

        for(Integer element : q) {
            System.out.println(element);
        }

        System.out.println(q + " ");




        

    }
}
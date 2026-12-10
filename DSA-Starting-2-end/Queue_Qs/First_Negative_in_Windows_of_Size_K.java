package Queue_Qs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import Recursion_DSA.linearSearch;

public class First_Negative_in_Windows_of_Size_K {
    public static void main(String[] args) {
        int[] arr = { -8, 2, 3, -6, 10 };
        int k = 2;
        Deque<Integer> dq = new ArrayDeque<>();
        List<Integer> ans = new ArrayList<>();

        // STEP-1- PROCESS FIRST WINDOW OF SIZE K
        for (int i = 0; i < k; i++) {
            int element = arr[i];
            if (element < 0) {
                dq.offerLast(i);
            }
        }
        // FIRST K ELEMENTS KO PROCESS KARNA CHAHTA HUN
        // FIRST WINDOW KA ANSWER STORE KARO
        if (dq.size() == 0) {
            ans.add(0);
        } else {
            ans.add(arr[dq.peekFirst()]);
        }

        // STEP-2-PROCESS REMAINING WINDOWS
        for (int i = k; i < arr.length; i++) {
            // REMOVE IRRELEVANT ELEMENTS
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // ADD OR INCLUDE NEW ELEMENTS
            int element = arr[i];
            if (element < 0) {
                dq.offerLast(i);
            }
            // FIND OR STORE ANSWER FOR CURRENT WINDOWS
            if (dq.size() == 0) {
                ans.add(0);
            } else {
                ans.add(arr[dq.peekFirst()]);
            }
        }
        System.out.println(ans);
    }
}

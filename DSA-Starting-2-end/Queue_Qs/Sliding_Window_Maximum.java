package Queue_Qs;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class Sliding_Window_Maximum {
    public static void main(String[] args) {
        Deque<Integer> dq = new LinkedList<>();

        int[] nums = { 1, 3, -1, -3, 5, 3, 6, 7 };
        int k = 3;
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        int ansIdx = 0;

        for (int i = 0; i < k; i++) {
            int element = nums[i];

            // check from right to left - if there is minimum so pop that
            while (!dq.isEmpty() && nums[dq.peekLast()] < element) {
                dq.pollLast();
            }

            dq.offerLast(i);
        }

        // STORE ANSWER
        ans[ansIdx] = nums[dq.peekFirst()];
        ansIdx++;

        // PROCESS REST WINDOW
        for (int i = k; i < nums.length; i++) {
            // REMOVE
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // ADDITION
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            // FIND ANSWER
            ans[ansIdx] = nums[dq.peekFirst()];
            ansIdx++;
        }
        System.out.println(Arrays.toString(ans));
    }
}
package Queue_Qs;

import java.util.LinkedList;
import java.util.Queue;

public class Stream_First_Non_Repeating {
    public static void main(String[] args) {
        Queue<Character> q = new LinkedList<>();
        StringBuilder ans = new StringBuilder();

        String s = "aabc";

        int[] freq = new int[26];

        for(char ch : s.toCharArray()) {
            // STEP - 1 : UPDATE FREQUENCY
            freq[ch - 'a']++;

            // STEP - 2 : ADD CHARACTER TO QUEUE
            q.offer(ch);

            // STEP - 3 : REMOVE REPEATATIVE CHARACTER
            while(!q.isEmpty() && freq[ch - 'a'] > 1) {
                q.poll();
            }

            // STEP - 4 : STORE ANSWER - FIRST NON REPEATING CHARACTER
            if(!q.isEmpty()) {
                ans.append(q.peek());
            }
            else {
                ans.append('#');
            }
        }
        ans.toString();
        System.out.println(ans);
    }
}

package Capgemini;

import java.util.HashMap;

/**
 * Frequency_of_numbers
 */
public class Frequency_of_numbers {

    public static void main(String[] args) {

        int[] arr = { 1, 2, 2, 3, 3, 3, 4 };

        HashMap<Integer, Integer> map = new HashMap<>();

        // for (int num : arr) {
        //     map.put(num, map.getOrDefault(num, 0) +  1);
        // }


        // ANOTHER SIMPLE ORIGINAL WAY OF CODE - >
        for(int num : arr) {
            if(map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            }
            map.put(num, 1);
        }
        System.out.println(map + " ");
    }
}
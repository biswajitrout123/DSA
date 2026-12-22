package Capgemini;

import java.util.Arrays;

public class Insertion_Sort {
    public static void main(String[] args) {
        int[] arr = {5, 3, 4, 1};
        for(int i = 1; i < arr.length; i++) {
            int key = i;
            int prev = i - 1;
            int currValue = arr[i];

            while(prev >= 0 && currValue < arr[prev]) {
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = currValue;
        }
        System.out.println(Arrays.toString(arr));
    }
}

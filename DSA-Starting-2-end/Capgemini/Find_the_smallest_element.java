package Capgemini;

public class Find_the_smallest_element {
    public static void main(String[] args) {
        int[] arr = { 10, 25, 5, 40, 15 };
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println(min);
    }
}

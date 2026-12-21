package Capgemini;

public class Find_the_second_largest_distinct_element {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 5, 40, 30 };
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }
        System.out.println(secondLargest);

    }

}

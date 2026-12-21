package Capgemini;

public class Find_the_sum_of_array_elements {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40 };
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println(sum);
    }
}

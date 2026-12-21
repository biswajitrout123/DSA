package Capgemini;

public class Find_the_largest_element {
    public static void main(String[] args) {
        int[] arr = {6,8,0,40,2,4,9,80,9,0};
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}

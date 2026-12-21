package Capgemini;

public class Fibonacci_series_using_recursion {
    public static int fibonaci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonaci(n - 1) + fibonaci(n - 2);
    }

    public static void main(String[] args) {
        for (int i = 0; i < 7; i++) {
            System.out.print(fibonaci(i) + " ");
        }
    }
}

package Capgemini;

public class swap_without_using_temp {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;

        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}

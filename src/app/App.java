package app;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        int sum = 0;
        int start;
        int finish;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter start number: ");
        start = scanner.nextInt();
        System.out.println("Enter finish number: ");
        finish = scanner.nextInt();

        for (int i = start; i <= finish; i++) {
            sum += i;
            System.out.println(i+")Num is "+i+", sum is " + sum);
        }
        System.out.println("Sum is "+sum);
    }


}

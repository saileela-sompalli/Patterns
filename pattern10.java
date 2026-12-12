
import java.util.Scanner;

public class pattern10 {
    public static void main(String args[]) {

        // BUTTERFLY PATTERN
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        // Upper Half
        for(int i = 1; i <= n; i++) {

            // Left-side stars
            for(int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Middle spaces
            for(int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Right-side stars
            for(int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower Half
        for(int i = n - 1; i >= 1; i--) {

            // Left-side stars
            for(int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Middle spaces
            for(int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Right-side stars
            for(int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        sc.close();
    }
}

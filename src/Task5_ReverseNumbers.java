import java.util.Scanner;

public class Task5_ReverseNumbers {

    public static void reverse(int n, Scanner sc) {
        if (n == 0) return;

        int x = sc.nextInt();   // read number
        reverse(n - 1, sc);     // recursive call
        System.out.print(x + " "); // print AFTER recursion
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");
        reverse(n, sc);
    }
}
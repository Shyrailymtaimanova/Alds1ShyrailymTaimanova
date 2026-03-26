import java.util.Scanner;

public class Task6_ReverseStrings {

    public static void reverse(int n, Scanner sc) {
        if (n == 0) return;               // base case
        String s = sc.nextLine();          // read a line
        reverse(n - 1, sc);                // recursive call
        System.out.println(s);             // print in reverse
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of strings: ");  // prompt
        int n = sc.nextInt();           // read number
        sc.nextLine();                  // consume leftover newline
        System.out.println("Enter your strings:");     // prompt
        reverse(n, sc);                 // start recursion
    }
}
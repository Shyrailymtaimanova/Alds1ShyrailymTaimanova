public class Task1_SumSquares {

    public static int sumSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumSquares(n - 1);
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(sumSquares(n));
    }
}
public static int sumSquares(int n) {
    if (n == 1) return 1; // base case
    return n * n + sumSquares(n - 1);
}

void main() {
}
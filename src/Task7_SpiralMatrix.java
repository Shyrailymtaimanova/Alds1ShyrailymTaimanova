public class Task7_SpiralMatrix {

    public static void fill(int[][] a, int top, int left, int bottom, int right, int num) {
        if (top > bottom || left > right) return;

        for (int i = left; i <= right; i++) a[top][i] = num++;
        for (int i = top + 1; i <= bottom; i++) a[i][right] = num++;
        if (top < bottom)
            for (int i = right - 1; i >= left; i--) a[bottom][i] = num++;
        if (left < right)
            for (int i = bottom - 1; i > top; i--) a[i][left] = num++;

        fill(a, top + 1, left + 1, bottom - 1, right - 1, num);
    }

    public static void main(String[] args) {
        int n = 4;
        int[][] a = new int[n][n];

        fill(a, 0, 0, n - 1, n - 1, 1);

        for (int[] row : a) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
    }
}
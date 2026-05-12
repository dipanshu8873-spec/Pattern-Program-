public class Pattern48 {
    public static void main(String[] args) {
        int[][] arr = new int[6][6];
        int n = 1;
        for (int d = 0; d <= 4; d++) {
            for (int p = 1; p <= 5 - d; p++) {
                arr[p + d][p] = n++;
            }
        }
        for (int r = 1; r <= 5; r++) {
            for (int c = 1; c <= r; c++) {
                System.out.print(arr[r][c] + " ");
            }
            System.out.println();
        }
    }
}

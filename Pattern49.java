public class Pattern49 {
    public static void main(String[] args) {
        int[][] arr = new int[6][6];
        int n = 1;
        for (int d = 0; d <= 4; d++) {
            int count = 5 - d;
            int[] vals = new int[count];
            for (int k = 0; k < count; k++) vals[k] = n++;
            if (d % 2 == 1) {
                for (int k = 0; k < count / 2; k++) {
                    int tmp = vals[k]; vals[k] = vals[count - 1 - k]; vals[count - 1 - k] = tmp;
                }
            }
            for (int p = 1; p <= count; p++) arr[p + d][p] = vals[p - 1];
        }
        for (int r = 1; r <= 5; r++) {
            for (int c = 1; c <= r; c++) System.out.print(arr[r][c] + " ");
            System.out.println();
        }
    }
}

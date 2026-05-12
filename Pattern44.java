public class Pattern44 {
    public static void main(String[] args) {
        int n = 1;
        for (int i = 1; i <= 4; i++) {
            int[] row = new int[i];
            for (int j = 0; j < i; j++) {
                row[j] = n++;
            }
            for (int j = i - 1; j >= 0; j--) {
                System.out.print(row[j] + " ");
            }
            System.out.println();
        }
    }
}

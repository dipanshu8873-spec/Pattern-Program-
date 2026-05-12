public class Pattern43 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            int start = 2 * i - 1;
            for (int j = 0; j < i; j++) {
                System.out.print((start + 2 * j) + " ");
            }
            System.out.println();
        }
    }
}

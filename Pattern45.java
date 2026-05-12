public class Pattern45 {
    public static void main(String[] args) {
        int n = 1;
        for (int i = 1; i <= 5; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(n + " ");
                n += 2;
            }
            System.out.println();
        }
    }
}

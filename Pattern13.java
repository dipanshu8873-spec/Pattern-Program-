public class Pattern13 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                int val;
                if (j % 2 == 1) {
                    val = (j - 1) * 5 + i;
                } else {
                    val = j * 5 - (i - 1);
                }
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}

public class Pattern33 {
    public static void main(String[] args) {
        for (int i = 4; i >= 0; i--) {
            for (int j = 0; j < 5; j++) {
                System.out.print((char)('A' + j * 5 + i) + " ");
            }
            System.out.println();
        }
    }
}

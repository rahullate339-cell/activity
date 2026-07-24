public class  pattern1 {
    public static void main(String[] args) {


        int n = 7;
        int k = 4;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= k; j++) {

                if (i == 1 || i == 4 || i == 7 || j == 1 || j == 4) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }

            }
            System.out.println();
        }
    }
}
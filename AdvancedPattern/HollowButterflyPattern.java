public class HollowButterflyPattern {
    public static void HollowButterflyPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {

                if (i == 1 || j == 1 || j == i || j == (n - (i + 1))) {
                    System.out.print(" * ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        // 2nd half
        for (int i = n; i >= n; i--) {
            for (int j = n; j <= i; j++) {

                System.out.print("*");

            }

        }

        System.out.println();
    }

    public static void main(String args[]) {
        HollowButterflyPattern(4);
    }
}

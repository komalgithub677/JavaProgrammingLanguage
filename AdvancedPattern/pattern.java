public class pattern {
    public static void star(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {

                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print("");
                }
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            // for (int j = 2; j >= (num); j++) {
            // System.out.print("*");
            // }
        }

        System.out.println();
    }

    public static void main(String args[]) {
        star(3);

    }

}

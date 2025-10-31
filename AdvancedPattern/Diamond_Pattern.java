public class Diamond_Pattern {
    public static void Diamond_Pattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                if (i != 0) {
                    System.out.print("*");
                }
            }
            System.out.println();
        }

        for(int j=2; j<=(n-i); j++){

        }
    }

    public static void main(String[] args) {
        Diamond_Pattern(5);
    }
}

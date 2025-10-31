package Array;

public class Cadanes {
    // public static void Cadanes(int numbers[]) {
    // int ms = Integer.MIN_VALUE;
    // int cs = 0;

    // for (int i = 0; i < numbers.length; i++) {
    // cs = cs + numbers[i];
    // if (cs < 0) {
    // cs = 0;
    // }
    // ms = Math.max(cs, ms);
    // }
    // System.out.println("our maxsuarray sum is:" + ms);
    // }

    public static void star(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j < n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print(k);
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        // int numbers[] = { -2, -3, 4, -1, -2, 1, 5, 2 };
        // Cadanes(numbers);
        star(5);

    }

}

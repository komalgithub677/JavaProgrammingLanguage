public class OperatorPQ2 {
    public static void main(String[] args) {
        int x = 270, y = 50, z = 120;
        if (x > y && y > z) {
            System.out.println("Hello");
        }
        if (x > y && z < x) {
            System.out.println("Java");
        }
        if ((y + 200) < x && (y + 50) < z) {
            System.out.println("Hello Java");
        }

    }

}


public class pattern {
    public static void Hollow_rectangle(int totrows, int totcols) {
        // outer loop
        for (int i = 1; i <= totrows; i++) {
            // innner loop
            for (int j = 1; j <= totcols; j++) {
                // cell-(i,j)
                if (i == 1 || i == totrows || j == 1 || j == totcols) {
                    // boundary cells
                    System.out.println("*");
                } else {
                    System.out.println("");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Hollow_rectangle(4, 5);
    }

}
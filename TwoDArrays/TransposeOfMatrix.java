public class TransposeOfMatrix {
    public static void TransposeOfMatrix(int matrix[][]) {
        System.out.println("Transpose of matrix is:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {

                System.out.print(matrix[i][j] + " ");

            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int row = 2;
        int col = 3;
        int[][] matrix = { { 2, 3, 7 }, { 5, 7, 8 } };

        // print transpos of matrix
        TransposeOfMatrix(matrix);

        // print transpos of matrix
        int transpose[][] = new int[col][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                transpose[i][j] = matrix[i][j];
            }
        }
        TransposeOfMatrix(transpose);

    }
}

public class SpiralMatrix {
    public static void SpiralMatrix(int matrix[][]) {
        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length - 1;
        int endCol = matrix[0].length - 1;

        while (startRow <= endRow && startCol <= endCol) {
            // top
            for (int j = startCol; j <= endCol; j++) {
                System.out.print(matrix[startRow][j] + "   ");
            }
            // Right
            for (int i = startRow; i <= endRow; i++) {
                System.out.print(matrix[i][endCol] + "  ");
            }
            // bottom
            for (int j = endCol - 1; j >= startCol + 1; j--) {
                if (startRow == endRow) {
                    break;
                }
                System.out.print(matrix[endRow][j] + "   ");
            }
            // left
            for (int i = endRow - 1; i >= startRow + 1; i--) {
                if (startCol == endCol) {
                    break;
                }
                System.out.print(matrix[i][startCol + 1] + "   ");

            }
            startCol++;
            startRow++;
            endCol--;
            endRow--;
        }
        System.out.println();
    }

    public static boolean StaircaseSearch(int matrix[][], int key) {
        int row = 0;
        int Col = matrix[0].length - 1;

        while (row < matrix.length && Col >= 0) {
            if (matrix[row][Col] == key) {
                System.out.println("found key at (" + row + " ," + Col + ")");
                return true;
            } else if (key < matrix[row][Col]) {
                Col--;
            } else {
                row++;
            }
        }
        System.out.println("key not found");
        return false;
    }

    public static void main(String[] args) {
        int matrix[][] = {
                { 10, 20, 30, 40 },
                { 15, 25, 35, 45 },
                { 27, 29, 37, 48 },
                { 32, 33, 39, 50 }
        };
        int key = 33;
        StaircaseSearch(matrix, key);
        SpiralMatrix(matrix);
    }
}
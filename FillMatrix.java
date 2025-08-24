 public class FillMatrix {
    public static void main(String[] args) {
        int rows = 3;
        int cols = 4;

        int[][] matrix = new int[rows][cols];

        // Fill using i + j
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = i + j;
            }
        }

        // Print matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}

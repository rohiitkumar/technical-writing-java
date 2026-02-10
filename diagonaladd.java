import java.util.Scanner;

public class diagonaladd {
    public static void main(String[] args) {

        int m = 4, n = 4;
        int[][] matrix = new int[m][n];
        int sum = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter elements of 4x4 matrix:");

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nOriginal Matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nDiagonal Elements:");
        for (int i = 0; i < m; i++) {
            sum += matrix[i][i];
            System.out.print(matrix[i][i] + " ");
        }

        System.out.println("\nSum of Diagonal Elements: " + sum);

        sc.close();
    }
}

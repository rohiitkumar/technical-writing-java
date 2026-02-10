import java.util.Scanner;

class Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] A = new int[n];
        int[] P = new int[n];

        int total = 1;

        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
            total *= A[i];
        }

        for (int i = 0; i < n; i++) {
            P[i] = total / A[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(P[i] + " ");
        }
    }
}

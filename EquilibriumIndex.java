public class EquilibriumIndex {
    public static void main(String[] args) {
        int[] arr = {-3, 2, 4, 1};
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            int leftSum = 0, rightSum = 0;
            for (int j = 0; j < i; j++) 
                leftSum += arr[j];
            for (int j = i + 1; j < n; j++) 
                rightSum += arr[j];
            if (leftSum == rightSum) count++;
        }
        System.out.println(count);
    }
}
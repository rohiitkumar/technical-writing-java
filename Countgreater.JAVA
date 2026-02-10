// PSEUDOCODE
// OBEJECTIVE

public class Countgreater {
    public static void main(String[] args) {
        int[] arr = {-3, 2, 5, 4, 7, 6, 7};
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < max) {
                count++;
            }
        }

        System.out.print(count);
    }
}

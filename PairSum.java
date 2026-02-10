
public class PairSum {
    public static void main(String[] args) {
        int[] arr = {3, -2, 1, 4, 3, 6, 8};
        int K = 10;
        

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == K) {
                    System.out.println("found " + arr[i] + ", " + arr[j]);
                    break;
                }
            }
        }

        
            System.out.println("no pair");
        
    }
}
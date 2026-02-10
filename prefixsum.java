import java.util.*;
public class prefixsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int Rsum[] = new int[arr.length];
        int Lsem[] = new int[arr.length];
        Rsum[arr.length-1] = 0;
        Lsem[0] = 0;
        for(int i=arr.length-2;i>=0;i--){
            Rsum[i] = Rsum[i+1] + arr[i+1];
        }
        for(int i=1;i<arr.length;i++){
            Lsem[i] = Lsem[i-1] + arr[i-1];
        }
        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(Rsum[i] == Lsem[i]){
                count++;
            }
        }
        System.out.println(count);
    }
}
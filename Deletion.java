public class Deletion {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int key = 30;   

        int[] newArr = new int[arr.length - 1];
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != key) {
                newArr[j] = arr[i];
                j++;
            }
        }

        System.out.println("Array after deletion:");
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i] + " ");
        }
    }
}

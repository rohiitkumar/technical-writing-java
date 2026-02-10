public class insertion{
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int pos = 3;      
        int ele = 25;     

        int[] newArr = new int[arr.length + 1];

        for (int i = 0, j = 0; i < newArr.length; i++) {
            if (i == pos - 1) {
                newArr[i] = ele;
            } else {
                newArr[i] = arr[j];
                j++;
            }
        }

        System.out.println("Array after insertion:");
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i] + " ");
        }
    }
}

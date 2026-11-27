public class L5 {
    public static void main(String[] args) {
        int[] arr = {1, 4, -2, 0, 8, 3};

        for (int i = 0; i < arr.length; i++) {
            arr[i] += 5;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
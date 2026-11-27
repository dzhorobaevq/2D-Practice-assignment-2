public class L2 {
    public static void main(String[] args) {
        int[] arr = {3, -2, 0, 7, -4, 5, -1, 8, -6, 2};

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                sum += arr[i];
            }
        }

        System.out.println("Sum: " + sum);
    }
}
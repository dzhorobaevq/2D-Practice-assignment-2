public class L8 {
    public static void main(String[] args) {
        int[] temp = {18, 20, 22, 19, 21, 24, 16};

        int sum = 0;
        for (int i = 0; i < temp.length; i++) {
            sum += temp[i];
        }
        double average = (double) sum / temp.length;

        int above = 0;
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] > average) {
                above++;
            }
        }

        System.out.println("Average: " + average + "; above: " + above);
    }
}
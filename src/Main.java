import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание №1");
        int[] inputArray1 = {10000, 20000, 30000, 40000, 50000};
        int sum = 0;
        int min = inputArray1[0];
        int max = inputArray1[0];
        float average = 0;
        for (int i : inputArray1) {
            sum += i;

            if (i < min) {
                min = i;
            }
            if (i > max) {
                max = i;
            }
            average = (float) sum / (inputArray1.length - 1);
        }
        System.out.println(" " + Arrays.toString(inputArray1));

        double[] outputArray1 = {sum, max, min, average};
        System.out.println(" " + Arrays.toString(outputArray1));

        System.out.println("Задание №2");
        int[] inputArray2 = {10000, 20000, 30000, 40000, 50000};
        System.out.println(" " + Arrays.toString(inputArray2));
        float[] outputArray2 = new float[inputArray2.length];
        int index = 0;
        for (int i : inputArray2) {
            outputArray2[index] = (float) (i * 0.13);
            index++;
        }
        System.out.println(" " + Arrays.toString(outputArray2));

        System.out.println("Задание №3");
        int[] inputArray3 = {7000, 3000, 5200, 4000, 12000};
        boolean [] outputArray3 = new boolean[inputArray3.length];
        index = 0;
        for (int i : inputArray3) {
            outputArray3[index] = i > 5000;
            index++;
        }
        System.out.println(" " + Arrays.toString(inputArray3));
        System.out.println(" " + Arrays.toString(outputArray3));

        System.out.println("Задание №4");
        int[] inputArray4 = {500, 1000, -500, 500, 500};
        boolean[] outputArray4 = new boolean[1];
        for (int i : inputArray4) {
            if (i >= 0) {
                outputArray4[0] = true;
            } else {
                outputArray4[0] = false;
                break;
            }
        }
        System.out.println(" " + Arrays.toString(inputArray4));
        System.out.println(" " + Arrays.toString(outputArray4));

        System.out.println(" Задание №5");
        int[] inputArray5 = {-1000, -500, 0, 500, 1000};
        int[] outputArray5 = new int[1];
        for (int i : inputArray5) {
            if (i > 0) {
                outputArray5[0]++;
            }
        }
        System.out.println(" " + Arrays.toString(inputArray5));
        System.out.println(" " + Arrays.toString(outputArray5));
    }
}

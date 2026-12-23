import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int[] array = new int[size];

        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }

        System.out.println(findMissingElement(array));
    }

    public static int findMissingElement(int[] array) {

        // IMPORTANT: +1 because one element is missing
        int n = array.length + 1;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int i = 0; i < array.length; i++) {
            actualSum = actualSum + array[i];
        }

        return expectedSum - actualSum;
    }
}
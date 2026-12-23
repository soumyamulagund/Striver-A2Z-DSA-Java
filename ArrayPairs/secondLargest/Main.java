import java.util.*;

public class Main {

    public static int secondlargestNumber(int[] array) {

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for(int i = 0; i < array.length; i++) {

            if(array[i] > max) {
                secondMax = max;
                max = array[i];
            }
            else if(array[i] > secondMax && array[i] < max) {
                secondMax = array[i];
            }
        }

        return secondMax;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[] array = new int[n];

        for(int i = 0; i < array.length; i++) {
            array[i] = scan.nextInt();
        }

        System.out.println(secondlargestNumber(array));
    }
}
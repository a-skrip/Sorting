import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] arrayInts = createRandomArrayInts();
        printArray(arrayInts);
        bubbleSort(arrayInts);
        System.out.println("**********");
        printArray(arrayInts);

    }

    public static void bubbleSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j + 1] < array[j]) {
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
    }

    public static int[] createRandomArrayInts() {
        Random random = new Random();
        return Arrays.stream(new int[30])
                .map(el -> el = random.nextInt(1, 100))
                .toArray();
    }

    public static void printArray(int[] arr) {
        Arrays.stream(arr)
                .forEach(System.out::println);
    }
}

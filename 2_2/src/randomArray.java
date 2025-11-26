import java.util.Random;

public class randomArray {
    public static void main(String[] args) {
        final int ARRAY_SIZE = 15;
        final int LAST_DIGITS = 5;
        int[] randomArray = generateRandomArray(ARRAY_SIZE);

        System.out.println("El array generado aleatoriamente es: ");
        printArray(randomArray);

        int[] sortedArray = selectionSort(randomArray);

        int[] cuttedArray = lastDigitsArray(sortedArray, LAST_DIGITS);

        System.out.println("\nLos "+LAST_DIGITS+" numeros mayores del array son: ");
        printArray(cuttedArray);
    }

    public static int[] lastDigitsArray(int[] array, int digits) {
        int[] cuttedArray = new int[digits];
        int cuttedArrayPosition = 0;
        for (int i = (array.length-digits); i < array.length; i++) {
            cuttedArray[cuttedArrayPosition] = array[i];
            cuttedArrayPosition++;
        }
        return cuttedArray;
    }

    public static int[] selectionSort(int[] selectionArray) {
        int min_value, min_position, buffer;
        for (int i = 0; i < selectionArray.length; i++) {
            min_value = selectionArray[i];
            min_position = i;
            for(int j = i; j < selectionArray.length; j++) {
                if(selectionArray[j] < min_value) {
                    min_value = selectionArray[j];
                    min_position = j;
                }
            }
            buffer = selectionArray[i];
            selectionArray[i] = min_value;
            selectionArray[min_position] = buffer;
        }
        return selectionArray;
    }

    public static int[] generateRandomArray(int size) {
        int[] randomArray = new int[size];

        for (int i = 0; i < randomArray.length; i++) {
            randomArray[i] = generateRandomNumber(101);
        }

        return randomArray;
    }

    public static int generateRandomNumber(int limit) {
        Random r1 = new Random();
        return r1.nextInt(limit);
    }

    public static void printArray(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (i == nums.length - 1) {
                System.out.print(nums[i]);
            } else {
                System.out.print(nums[i]+",");
            }
        }
    }
}
import java.util.Scanner;

public class sortArrays {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] inputArray = readIntArray(key,"Introduce el array para ordenar");

        System.out.println("Array ordenado por seleccion del minimo");
        int[] selectionSortArray = selectionSort(inputArray);
        printArray(selectionSortArray);
        System.out.println("\nArray ordenado por burbuja");
        int[] bubbleSortArray = bubbleSort(inputArray);
        printArray(bubbleSortArray);
    }

    public static int[] bubbleSort(int[] bubbleArray) {
        int buffer;
        for (int i = 0; i < bubbleArray.length; i++) {
            for (int j = 0; j < (bubbleArray.length-i)-1; j++) {
                if (bubbleArray[j] > bubbleArray[j + 1]) {
                    buffer = bubbleArray[j + 1];
                    bubbleArray[j + 1] = bubbleArray[j];
                    bubbleArray[j] = buffer;
                }
            }
        }
        return bubbleArray;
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

    public static int[] readIntArray(Scanner key, String message) {
        boolean error = false;
        int[] nums = {};
        do {
            try {
                System.out.println(message);
                String input = key.next();
                String[] inputArray = input.split(",");
                nums = new int[inputArray.length];
                for (int i = 0; i < inputArray.length; i++) {
                    nums[i] = Integer.parseInt(inputArray[i]);
                }
                error = false;
            } catch (NumberFormatException e) {
                error = true;
                System.out.println("Introduce solo numeros separados por comas");
                key.nextLine();
            }
        } while (error);
        return nums;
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
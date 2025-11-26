import java.util.Scanner;

public class checkSameNumbersArrays {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] inputArray1 = readIntArray(key,"Introduce el primer array para comprobar si tienen los mismos numeros");
        int[] inputArray2 = readIntArray(key,"Introduce el segundo array para comprobar si tienen los mismos numeros");
        if(checkSameElementsTwoArrays(inputArray1, inputArray2)) {
            System.out.println("Los dos arrays son iguales");
        } else {
            System.out.println("Los dos arrays son diferentes");
        }
    }

    public static boolean checkSameElementsTwoArrays(int[] inputArray1, int[] inputArray2) {
        if (inputArray1.length != inputArray2.length) {
            return false;
        }

        int[] sortedArray1 = selectionSort(inputArray1);
        int[] sortedArray2 = selectionSort(inputArray2);
        for (int i = 0; i < inputArray1.length; i++) {
            if(sortedArray1[i] != sortedArray2[i]) {
                return false;
            }
        }
        return true;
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
}
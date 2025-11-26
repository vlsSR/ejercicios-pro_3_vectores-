import java.util.InputMismatchException;
import java.util.Scanner;

public class removeElementsArray {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] inputArray = readIntArray(key, "Introduce el array para eliminar caracteres");
        int startPosition = 0;
        int endPosition = 0;
        do {
            startPosition = readValidInt(key, "Introduce la posicion inicial", 0, inputArray.length);
            endPosition = readValidInt(key, "Introduce la posicion final", 0, inputArray.length);
        } while (startPosition == endPosition || startPosition > endPosition);
        int[] removedArray = removeArrayPositions(inputArray, startPosition, endPosition);
        printArray(removedArray);
    }

    public static int[] removeArrayPositions(int[] inputArray, int startPosition, int endPosition) {
        int[] removedArray = new int[inputArray.length-(endPosition-startPosition)-1];
        for (int i = 0; i < inputArray.length; i++) {
            if (i < startPosition) {
                removedArray[i] = inputArray[i];
            } else if (i > endPosition) {
                removedArray[i-(endPosition-startPosition)-1] = inputArray[i];
            }
        }
        return removedArray;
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

    public static int readValidInt(Scanner key, String message, int min, int max) {
        int validInt;
        do {
            validInt = readInt(key, "Introduce la posicion valida (positiva y menor que el tamaño del primer array)");
        } while (validInt < min || validInt > max);
        return validInt;
    }

    public static int readInt(Scanner key, String message) {
        int num = 0;
        boolean error = false;
        do {
            try {
                System.out.println(message);
                num = key.nextInt();
                error = false;
            } catch (InputMismatchException e) {
                System.out.println("Introduce solo numeros");
                key.next();
                error = true;
            }
        } while (error);
        return num;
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
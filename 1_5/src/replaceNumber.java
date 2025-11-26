import java.util.InputMismatchException;
import java.util.Scanner;

public class replaceNumber {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] intArray = readIntArray(key);
        int removeNumber = readInt(key, "Introduce el numero que quieres quitar del array");
        int insertNumber = readInt(key, "Introuce el numero que quieres insertar en su lugar");
        int[] replacedArray = replaceNumberArray(intArray,removeNumber,insertNumber);
        printArray(replacedArray);
    }

    public static int[] replaceNumberArray(int[] intArray, int removeNumber, int insertNumber) {
        int[] newArray = new int[intArray.length];
        for (int i = 0; i < intArray.length; i++) {
            if (intArray[i] == removeNumber) {
                newArray[i] = insertNumber;
            } else {
                newArray[i] = intArray[i];
            }
        }
        return newArray;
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

    public static int[] readIntArray(Scanner key) {
        boolean error = false;
        int[] nums = {};
        do {
            try {
                System.out.println("Introduce numeros separados por comas");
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
}

import java.util.InputMismatchException;
import java.util.Scanner;

public class insertArray {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] firstArray = readIntArray(key, "Introduce el primer array");
        int[] secondArray = readIntArray(key, "Introduce el segundo array");
        int position = 0;
        do {
            position = readInt(key, "Introduce la posicion valida (positiva y menor que el tamaño del primer array)");
        } while (position < 0 || position > firstArray.length);

        int[] newArray = insertTwoArrays(firstArray, secondArray, position);
        printArray(newArray);
    }

    public static int[] insertTwoArrays(int[] firstArray, int[] secondArray, int insertPosition) {
        int[] newArray = new int[firstArray.length+secondArray.length];
        int position = 0;
        int firstArrayCounter;

        for (firstArrayCounter=0; firstArrayCounter < insertPosition; firstArrayCounter++) {
            newArray[position] = firstArray[firstArrayCounter];
            position++;
        }

        for (int i=0; i < secondArray.length; i++) {
            newArray[position] = secondArray[i];
            position++;
        }

        for (int i = firstArrayCounter; i < firstArray.length; i++) {
            newArray[position] = firstArray[i];
            position++;
        }

        return newArray;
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
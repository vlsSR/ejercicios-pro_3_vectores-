import java.util.InputMismatchException;
import java.util.Scanner;

public class searchPosition {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] intArray = readIntArray(key);
        int searchNumber = readInt(key, "Introduce el numero para buscar su posicion");
        int position = searchIntPosition(intArray, searchNumber);
        if (position == -1) {
            System.out.println("No se encontro el numero para buscar");
        } else {
            System.out.println("La posicion del numero es "+position);
        }
    }

    public static int searchIntPosition(int[] intArray, int searchNumber) {
        for (int i = 0; i < intArray.length; i++) {
            if (intArray[i] == searchNumber) {
                return i;
            }
        }
        return -1;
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

import java.util.InputMismatchException;
import java.util.Scanner;

public class searchNumberRepited {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] intArray = readIntArray(key);
        int searchNumber = readInt(key, "Introduce un numero positivo para comprobar si esta en el vector");
        int counter = countSearchNumber(intArray, searchNumber);
        if (counter == 0) {
            System.out.println("El numero "+searchNumber+" no se encuentra en el vector");
        } else {
            System.out.println("El numero "+searchNumber+" se encuentra un total de: "+counter+" veces");
        }
    }

    public static int countSearchNumber(int[] intArray, int searchNumber) {
        int counter = 0;
        for (int i = 0; i < intArray.length; i++) {
            if (intArray[i] == searchNumber) {
                counter++;
            }
        }
        return counter;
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

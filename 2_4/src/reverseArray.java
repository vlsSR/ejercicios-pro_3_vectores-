import java.util.Scanner;

public class reverseArray {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] inputArray = readIntArray(key,"Introduce el primer array para darle la vuelta");
        System.out.println("\nEl array invertido es: ");
        printArray(reverseInputArray(inputArray));
    }

    public static int[] reverseInputArray(int[] inputArray) {
        int aux;
        for (int i = 0; i < inputArray.length/2; i++) {
            aux = inputArray[i];
            inputArray[i] = inputArray[inputArray.length-(i+1)];
            inputArray[inputArray.length-(i+1)] = aux;
        }
        return inputArray;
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
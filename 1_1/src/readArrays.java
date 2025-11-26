import java.util.InputMismatchException;
import java.util.Scanner;

public class readArrays {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] nums;
        nums = readArray(key);
        printArray(nums);
    }

    public static int[] readArray(Scanner key) {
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

import java.util.Scanner;

public class addArray {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] firstArray = readIntArray(key, "Introduce el primer array");
        int[] secondArray = readIntArray(key, "Introduce el segundo array");
        int[] newArray = addTwoArrays(firstArray, secondArray);
        printArray(newArray);
    }

    public static int[] addTwoArrays(int[] firstArray, int[] secondArray) {
        int[] newArray = new int[firstArray.length+secondArray.length];
        int position = 0;
        for (int i = 0; i < firstArray.length; i++) {
            newArray[position] = firstArray[i];
            position++;
        }
        for (int i = 0; i < secondArray.length; i++) {
            newArray[position] = secondArray[i];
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

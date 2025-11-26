import java.util.Scanner;

public class addTwoArrays {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] inputArray1, inputArray2;
        do {
            System.out.println("Introduce dos arrays del mismo tamaño para sumarlos");
            inputArray1 = readIntArray(key, "Introduce el primer array");
            inputArray2 = readIntArray(key, "Introduce el segundo array");
        } while (inputArray1.length != inputArray2.length);
        int[] resultArray = addArrays(inputArray1, inputArray2);
        System.out.println("El array sumado es: ");
        printArray(resultArray);
    }

    public static int[] addArrays(int[] array1, int[] array2) {
        int[] resultArray = new int[array1.length];
        for (int i = 0; i < array1.length; i++) {
            resultArray[i] = array1[i] + array2[i];
        }
        return resultArray;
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
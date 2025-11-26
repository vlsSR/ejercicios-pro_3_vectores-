import java.util.Scanner;

public class sameArrays {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        int[] inputArray1 = readIntArray(key,"Introduce el primer array para comprobar si tienen los mismos numeros en el mismo orden");
        int[] inputArray2 = readIntArray(key,"Introduce el segundo array para comprobar si tienen los mismos numeros en el mismo orden");
        if(checkSameNumbersTwoArrays(inputArray1, inputArray2)) {
            System.out.println("Los dos arrays son iguales");
        } else {
            System.out.println("Los dos arrays son diferentes");
        }
    }

    public static boolean checkSameNumbersTwoArrays(int[] inputArray1, int[] inputArray2) {
        if (inputArray1.length != inputArray2.length) {
            return false;
        }

        for (int i = 0; i < inputArray1.length; i++) {
            if (inputArray1[i] != inputArray2[i]) {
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
}
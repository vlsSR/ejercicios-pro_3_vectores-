import java.util.Random;

public class randomNumbersCounter {
    public static void main(String[] args) {
        int[] randomArray = generateRandomArray(20, 10);
        int[] numberAndTimes = getMostRepitedNumber(randomArray, 10);
        printArray(randomArray);
        System.out.println("\nEl numero mas repetido "+numberAndTimes[0]+" se ha repetido un total de "+numberAndTimes[1]+" veces");
    }

    public static int[] getMostRepitedNumber(int[] randomArray, int limit) {
        /*La posicion del array indica el numero que es, sindo n+1
        Y el numero dentro de esa posicion la cantidad de veces que ha salido*/

        int[] numberCounters = new int[limit];
        for(int i = 0; i < randomArray.length; i++) {
            numberCounters[randomArray[i]-1] += 1;
        }

        int maxNumber = Integer.MIN_VALUE;
        int maxNumberPosition = 0;
        for (int i = 0; i < numberCounters.length; i++) {
            if (numberCounters[i] > maxNumber) {
                maxNumberPosition = i;
                maxNumber = numberCounters[i];
            }
        }

        return new int[]{maxNumberPosition+1, maxNumber};
    }

    public static int[] generateRandomArray(int size, int limit) {
        int[] randomArray = new int[size];

        for (int i = 0; i < randomArray.length; i++) {
            randomArray[i] = generateRandomNumber(limit)+1;
        }

        return randomArray;
    }

    public static int generateRandomNumber(int limit) {
        Random r1 = new Random();
        return r1.nextInt(limit);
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
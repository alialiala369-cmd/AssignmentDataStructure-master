package Ass1;

public class Q1 {
    public void cloneArray(int[] numbers, int []numbers1) {
        int []margeArrays = new int[numbers.length + numbers1.length];
        for (int i = 0; i < numbers.length; i++) {
            margeArrays[i] = numbers[i];
        }
        for (int i = 0; i < numbers1.length; i++) {
            margeArrays[i + numbers.length] = numbers1[i];
        }

        System.out.println("Array After Merging: ");
        for(int num: margeArrays){
            System.out.print(num + " ");
        }
        System.out.println("\n\n");

    }
}

package Ass1;

public class Q3 {
    public void RemoveElement(int []numbers3, int index){
        if(index < 0 || index >= numbers3.length){
            System.out.println("Index Out of Bounds");
            return;
        }
        System.out.println("Deleting element at index: " + index + " (value: " + numbers3[index] + ")");

        for (int i = index; i < numbers3.length -1; i++){
            numbers3[i] = numbers3[i + 1];
        }
        numbers3[numbers3.length - 1] = 0;

        System.out.println("Array after Deletion: ");
        for(int num: numbers3){
            System.out.print(num + " ");
        }
        System.out.println();

    }
}

package Ass1;
import java.util.Random;
import java.util.random.RandomGenerator;
public class Q2 {
    public void RemoveARandom(int[] numbers3) {
        Random rand = new Random();
        int count = 0;
        while (count < numbers3.length){
            int randomIndex = rand.nextInt(numbers3.length);
            if (numbers3[randomIndex] != -1)
                System.out.print("Deleted: " +numbers3[randomIndex] + " ,");
            numbers3[randomIndex] = -1;
            count++;
            //System.out.print(numbers3[randomIndex] + " ");
        }
        System.out.println("All elements deleted (marked as -1).");
        System.out.println(numbers3.length);
    }
}

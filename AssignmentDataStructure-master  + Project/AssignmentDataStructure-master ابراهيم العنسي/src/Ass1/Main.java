package Ass1;

import java.util.Scanner;

public class Main {
    public  static void main(String[] args) {
        // Q1
        Q1 q1 = new Q1();
        int []numbers = {1,2,3,4,5};
        int []numbers1 =  {6,7,8,9,10};
        q1.cloneArray(numbers,numbers1);

        //Q2
        Q2 q2 = new Q2();
        int  []numbers3 =  {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25};
        q2.RemoveARandom(numbers3);

        //Q3
        /*int []numbers4 = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        Q3 q3 = new Q3();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter numbers to Delete index between 0 and 14: ");
        int userInput = input.nextInt();
        q3.RemoveElement(numbers4,userInput);*/

        //Q4
        int []numbers5 = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25};
        Q4 q4 = new Q4();
        q4.reverse(numbers5);
    }
}

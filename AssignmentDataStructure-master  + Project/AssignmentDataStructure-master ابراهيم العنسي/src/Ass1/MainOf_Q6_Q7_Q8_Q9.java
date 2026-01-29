package Ass1;

public class MainOf_Q6_Q7_Q8_Q9 {
    public static void main(String[] args) {
        Q6<Integer> L1 = new Q6<>();
        L1.addList(10);
        L1.addList(20);
        L1.addList(30);
        L1.addList(40);
        L1.display();

        L1.isEmpty();
        L1.size();
        L1.rotate();
        L1.display();


        // Q7
        Q7<Integer> L2 = new Q7<>();
        L2.addList(10);
        L2.addList(20);
        L2.addList(30);
        L2.addList(40);
        L2.addList(50);
        L2.addList(60);
        L2.display();

        L2.isEmpty();
        L2.search(20);


        // Q8
        Q8<Integer> L3 = new Q8<>();
        L3.addList(10);
        L3.addList(20);
        L3.addList(30);
        L3.addList(40);
        L3.addList(50);
        L3.addList(60);
        L3.addList(70);
        L3.addList(80);
        L3.addList(90);
        L3.addList(100);
        L3.display();

        L3.findIndex(10);


        // Q9
        Q9<Integer> L4 = new Q9<>();
        L4.addFirst(10);
        L4.addFirst(20);
        L4.addFirst(30);
        L4.addFirst(40);
        L4.addFirst(50);
        L4.addFirst(60);
        L4.addFirst(70);
        L4.addFirst(80);
        L4.addFirst(90);
        L4.addFirst(100);
        L4.remove(10);

    }
}

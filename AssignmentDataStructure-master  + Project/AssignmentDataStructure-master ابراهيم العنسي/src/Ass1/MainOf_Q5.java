package Ass1;

public class MainOf_Q5 {
    public static void main(String[] args) {
        Q5<Integer> L1 = new Q5<>();
        Q5<Integer> L2 = new Q5<>();
        Q5<Integer> L3 = new Q5<>();

        L1.addList(10);
        L1.addList(20);
        L1.display();

        L2.addList(30);
        L2.addList(40);
        L2.display();

        L3.addList(50);
        L3.addList(60);
        L3.addList(70);
        L3.display();

        L1.concatenate(L2);
        L1.display();

        L1.concatenate(L3);
        L1.display();

    }
}

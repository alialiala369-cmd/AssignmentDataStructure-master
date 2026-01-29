package Ass1;


import org.w3c.dom.Node;

public class Q5<E> {
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    // concatenate
    public void concatenate(Q5<E> list2){
        if (list2 == null || list2.head == null){
            return;
        }

        if (this.head == null){
            this.head = list2.head;
            this.tail = list2.tail;
        }else {
            this.tail.next = list2.head;
            this.tail = list2.tail;
        }

        this.size += list2.size;
    }

    private static class Node<E> {
        E data;
        Node<E> next;
        Node(E data){
            this.data = data;
        }
    }

    public void addList(E data){
        Node<E> newNode = new Node<>(data);
        if (head == null){
            head = tail = newNode;
        }else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }


    public void display(){
        Node<E> temp = head;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

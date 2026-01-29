package Ass1;

public class Q13<E>{
    private Node<E> tail;
    private int size;

    public Q13() {
        tail = null;
        size = 0;
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size() == 0;
    }


    public E getFirst(){
        return tail.getNext().getData();
    }

    public E getLast(){
        return tail.getData();
    }

    public void addFirst(E data){
        if (isEmpty()){
            Node<E> newNode = new Node<E>(data, null);
            tail = newNode;
            newNode.setNext(tail);
        }
        else {
            Node<E> newNode = new Node<E>(data, tail.getNext());
            tail.setNext(newNode);
        }
        size++;
    }

    public void addLast(E data){
        addFirst(data);
        tail = tail.getNext();
    }

    /*public void removeFirst(){
        if (isEmpty()){
            System.out.println("The list is empty");
        }
        //if (size() == 1){
        //    tail = null;
       //
        //}

        if (tail == tail.getNext()){
            tail = null;
        }
        else {
            tail.setNext(tail.getNext().getNext());
        }
        size--;

    }*/



    // another way
    public E removeFirst(){
        if (isEmpty()){
            System.out.println("The list is empty");
            return null;
        }
        E delete = tail.getNext().getData();
        /*if (size() == 1){
            tail = null;
        }*/

        if (tail == tail.getNext()){
            tail = null;
        }
        else {
            tail.setNext(tail.getNext().getNext());
        }
        size--;
        return delete;

    }

    public E removeLast(){
        if (isEmpty()){
            return null;
        }
        E delete = tail.getData();
        if (tail == tail.getNext()){
            tail = null;
        }else {
            Node<E> temp = tail.getNext();
            while (temp.getNext() != tail){
                temp = temp.getNext();
            }
            temp.setNext(tail.getNext());
            tail = temp;
        }
        size--;
        return delete;

    }


    // display function
    public void display(){
        if (isEmpty()){
            System.out.println("The list is empty");
            return;
        }
        else {
            Node<E> temp = tail.getNext();
            do {
                System.out.println(temp.getData() + "------> ");
                temp = temp.getNext();
            }while (temp != tail.getNext());
            System.out.println("go first (" +temp.getData() + ")");

        }
    }



    // Q13 <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
    public void insertAtPositionCircular(E data, int position){
        Node<E> newNode = new Node<>(data, null);
        if (isEmpty()){
            tail = newNode;
            tail.setNext(tail);
        }
        else if (position == 1){
            newNode.setNext(tail.getNext());
            tail.setNext(newNode);
        }
        else {
            Node<E> prev = tail.getNext();
            prev.setNext(newNode);
            if (prev == tail){
                tail = newNode;
            }
        }
        size++;
    }




    class Node<E>{
        private E data;
        private Node<E> next;

        public Node(E data, Node<E> next){
            this.data = data;
            this.next = next;
        }

        public E getData(){
            return data;
        }
        public void setData(E data){
            this.data = data;
        }
        public Node<E> getNext(){
            return next;
        }
        public void setNext(Node<E> next){
            this.next = next;
        }
    }
}

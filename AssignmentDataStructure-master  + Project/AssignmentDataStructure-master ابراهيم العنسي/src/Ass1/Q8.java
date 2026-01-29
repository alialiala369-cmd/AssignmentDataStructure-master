package Ass1;

public class Q8<E> {
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;


    public int size(){
        return  size;
    }

    public boolean isEmpty(){
        return size() == 0;
    }

    public void addList(E data){
        Node<E> newNode = new Node<>(data, null);
        if (isEmpty()){
            head = tail = newNode;
        }
        else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }


    public void findIndex(E dataValue){
        if (isEmpty()){
            System.out.println("is Empty");
            return;
        }
        else {
            Node<E> temp = head;
            int index = 1;
            while(temp != null){
                if (temp.getData().equals(dataValue)){
                    System.out.println("\n" + index);
                    return;
                }
                temp = temp.getNext();
                index++;
            }
            System.out.println("\n-1");
            return;
        }
    }




    public void display(){
        if (isEmpty()){
            System.out.println("Empty");
        }
        else{
            Node<E> temp = head;
            while( temp != null){
                System.out.print(temp.getData() + "----> ");
                temp = temp.getNext();
            }
            System.out.print("null");
        }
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

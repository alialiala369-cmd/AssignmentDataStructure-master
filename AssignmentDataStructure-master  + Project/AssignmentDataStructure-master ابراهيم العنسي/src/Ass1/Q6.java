package Ass1;

public class Q6<E> {
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size() == 0;
    }

    public void rotate(){
        if (isEmpty() || size == 1){
            return;
        }

        tail.setNext(head);

        Node<E> current = head;
        while(current.getNext() != tail){
            current = current.getNext();
        }
        tail.setNext(head);

        head = tail;
        tail = current;
        tail.setNext(null);

    }

    public void addList(E data){
        Node<E> newNode = new Node<>(data, null);
        if(isEmpty()){
            head = tail = newNode;
        }else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }


    public void display(){
        Node<E> temp = head;
        while(temp != null){
            System.out.print(temp.getData() + " ");
            temp = temp.getNext();
        }
        System.out.println("null");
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
        public Node<E> getNext(){
            return next;
        }
        public void setNext(Node<E> next){
            this.next = next;
        }
        public void setData(E data){
            this.data = data;
        }
    }
}

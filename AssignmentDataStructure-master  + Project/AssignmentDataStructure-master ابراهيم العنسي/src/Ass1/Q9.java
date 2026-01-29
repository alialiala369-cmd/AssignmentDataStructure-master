package Ass1;

public class Q9<E> {
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size() == 0;
    }

    public void addFirst(E data){
        Node<E> newNode = new Node(data, null);
        head = newNode;
        if(isEmpty()){
            tail = head;
        }
        size++;
    }

    public E removeFirst(){
        if(isEmpty()){
            return null;
        }
        E delete = head.getData();
        head = head.getNext();
        size--;
        if (isEmpty()){
            tail = head;
        }
        return delete;
    }

    public E removeLast(){
        if(isEmpty()){
            return null;
        }
        E delele = tail.getData();
        if (head == tail){
            head = null;
            tail = null;
        }else {
            Node<E> temp = head;
            while (temp.getNext() != tail){
                temp = temp.getNext();
            }
            temp.setNext(null);
            tail = temp;
        }
        size--;
        return delele;
    }

    public E remove(int position){
        if (isEmpty()){
            return null;
        }
        if(position < 1 || position > size || isEmpty()){
            System.out.println("Position out of range");
            return null;
        }
        if (position == 1){
            return removeFirst();
        }
        if(position == size){
            return removeLast();
        }
        Node<E> temp = head;
        for (int i = 1; i < position-1; i++){
            temp = temp.getNext();
        }

        Node<E> target = temp.getNext();
        if (target == null) return null;
        E deleted = target.getData();

        temp.setNext(target.getNext());

        size--;
        return deleted;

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
        public void setData(E data){
            this.data = data;
        }
        public void setNext(Node<E> next){
            this.next = next;
        }
    }

}

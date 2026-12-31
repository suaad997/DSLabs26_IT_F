package Stack;

import DoublyLinkedList.DoublyLinkedList;

public class DLinkedStack<E> implements Stack<E> {
    DoublyLinkedList<E> dlist =new DoublyLinkedList<E>();
    @Override
    public void push(E data) {
           dlist.addFirst(data);
    }

    @Override
    public E top() {
        return dlist.getFirst();
    }

    @Override
    public E pop() {
        return dlist.removeFirst();
    }

    @Override
    public int size() {
        return dlist.size();
    }

    @Override
    public boolean isEmpty() {
        return dlist.isEmpty();
    }
    public void display(){
        dlist.display2();
    }
}

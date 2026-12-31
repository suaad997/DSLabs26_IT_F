package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> dlist =new DoublyLinkedList<Integer>();
        dlist.addFirst(1);
        dlist.addFirst(2);
        dlist.addFirst(3);
        dlist.addFirst(4);
        dlist.addLast(9);
        dlist.addLast(7);     //    3  2 1 9
        dlist.removeFirst();
        dlist.removeLast();
        System.out.println(dlist.getFirst());//3
        System.out.println(dlist.getLast());//9
        dlist.display();  //null<--header<-->3<--> 2<--> 1<--> 9 <-->trailer-->null




    }

}

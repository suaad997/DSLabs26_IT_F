package Stack;

public interface Stack<E> {
     void push(E data);
     E top();
     E pop();
     int size();
     boolean isEmpty();


}

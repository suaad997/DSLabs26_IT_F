package Stack;

public class Main {
    public static void main(String[] args) {
        DLinkedStack<Integer> lstack =new DLinkedStack<Integer>();
        lstack.push(1);
        lstack.push(9);
        lstack.push(6);
        lstack.push(8);
        lstack.push(3);
        lstack.pop();
        lstack.pop();
        System.out.println("top is:"+lstack.top());
        lstack.display();

    }
}

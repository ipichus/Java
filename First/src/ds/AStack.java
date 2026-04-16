package ds;
import.java.util.HashMap;

public class AStack {
public static void main(String[]args) {
Stack<Integer> obj= new Stack<Integer>();
obj.push(50);
obj.push(30);
obj.push(20);
obj.push(10);
obj.pop();
System.out.println(obj.peek());
System.out.println(obj);
}
}
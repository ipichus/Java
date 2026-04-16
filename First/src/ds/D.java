package ds;

import.java.util.HashMap;
import.java.util.LinkedList;


public class D {
	
public static void main(String[]args) {
Stack<Integer> obj= new Stack<Integer>();
//Queue<Integer> obj= new LinkedList<Integer>();
//PriorityQueue<Integer> obj= new PriorityQueue<Integer>();
//Queue<Integer> obj= new ArrayDeque<Integer>();
//obj.add(20)//Queue
obj.push(50);//Stack
obj.push(30);
obj.push(20);
obj.push(10);
obj.pop();//Stack
//obj.poll()//Queue
System.out.println(obj.peek());
System.out.println(obj);
}
}



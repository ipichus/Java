//->ArrarList

package ds;

import java.util.ArrayList;

public class AList {
public static void main(String[]args) {
ArrayList obj= new ArrayList();
obj.add("pink");
obj.add("blue");
obj.add("hi");
obj.add("welcome");
obj.add("good");
obj.add("06");
obj.set(0, "white");
obj.remove(6);

System.out.println(obj);
System.out.println(obj.get(0));
System.out.println(obj.size());
System.err.print(obj.contains("blue"));
}

}

/-> LinkedList
//import java.util.LinkedList;
//LinkedList<String obj>=new LinkedList<String>();
//obj.removeFirst();
//obj.removeLast();
//System.out.println(obj.getFirst());
//System.out.println(obj.getLast());


//->Vector
//Vector<String>obj= new Vector<String>();


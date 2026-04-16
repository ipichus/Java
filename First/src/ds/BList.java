package ds;
//import java.util.HashSet;
//import java.util.LinkedHashSet;
import java.util.TreeSet;

public class BList {
public static void main(String[]args) {
//HashSet<String> obj= new HashSet<String>();
//LinkedHashSet<String> obj= new LinkedHashSet<String>();
TreeSet<Integer> obj= new TreeSet<Integer>();
//obj.add("yellow");
//obj.add("blue");
//obj.add("red");
//obj.add("green");
//obj.remove("red");
obj.add(2);
obj.add(5);
obj.add(8);
obj.add(4);

System.out.println(obj);
//System.out.println(obj.contains("blue"));
}

}
//No duplicate in all 3 types of set
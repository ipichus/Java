//String Buffer

package demo;

public class Main1 {
public static void main(String[]args) {
StringBuffer obj=new StringBuffer("Hello");
obj.append(" world");
obj.insert(5, "java");
obj.replace(0, 5, "Hi");
obj.delete(2, 6);
System.out.println(obj);
}
}

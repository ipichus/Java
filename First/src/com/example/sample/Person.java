package com.example.sample;

public class Person {
String name;
Person(String n){
	name=n;
	System.out.println(name);
}
public static void main(String[]args) {
	Person p = new Person("Pichu");
}

}

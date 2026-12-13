package CoreJava.OOPS;
import java.util.*;

class Parent{
	Parent(){
		System.out.println("paretn");
	}
}
class Child extends Parent{
	Child(){
		System.out.println("child");
	}
}
public class Inheritance2 {
    public static void main(String[] args) {
        Child child = new Child();
    }
}

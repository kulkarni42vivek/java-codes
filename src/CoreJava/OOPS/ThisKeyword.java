package CoreJava.OOPS;

class ObjectTwo{
	private String name ;
	private String test ;
	ObjectTwo(String name){
		this.name = name; // 1. refers to instance variable 
	}
	
	ObjectTwo(String name , String test){
		this(name); // 2. constructor chaining
		this.test = test;
	}
	
	public ObjectTwo getObject() {
		return this; // 3. return current object instance
	}
	
	public void test() {
		test2(this); // 4. passing to new method
	}
	public void test2(ObjectTwo obj) {
		System.out.println(obj.name);
	}
}

public class ThisKeyword {
	public static void main(String[] args) {
		
	}
}

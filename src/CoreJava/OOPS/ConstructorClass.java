package CoreJava.OOPS;

// CONSTUICTOR DEMONSTRATION
// NO RETURN TYPE , TO INITIALLIZE FIELDS
class ClassWithConstructors{
	
    int id ;
    String name ;

    // PARAMETERIZED CONSTRUCTOR
    public ClassWithConstructors(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // DEFAULT CONSTRUCTOR
    // IF INVOKED DEFAULT VALUES WILL BE SET LIKE NULL , NULL STRING , ID - 0 , NAME - NULL
    public ClassWithConstructors( ) {
        System.out.println("this is default constructor");
    }

    // CONSTRUCTOR OVERLOADING
    public ClassWithConstructors(int a , int b , int c){
        this.id = a;
    }
    
    // COPY CONSTRUCTOR
    public ClassWithConstructors(ClassWithConstructors obj) {
    	this.id = obj.id;
    	this.name = obj.name;
    }
   
    public String toString() {
    	return "OBJ VALUES ARE --> " + this.id + " NAME --> " + this.name;
    }
}
public class ConstructorClass {
    public static void main(String[] args) {
    	ClassWithConstructors st = new ClassWithConstructors();
    	ClassWithConstructors st1 = new ClassWithConstructors(1,"hello");
    	ClassWithConstructors st2 = new ClassWithConstructors(1,2,3);
    	
    	System.out.println(st);
    	System.out.println(st1);
    	System.out.println(st2);
    	

    }
}

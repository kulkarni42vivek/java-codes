package LLD.patterns;

// CREATINAL DESIGN PATTERN - SINGLETON 
// ONE OBJECT CAN BE CREATD , NO MULTIPLE OBJECTS

// TYPE ONE - LAZY INITIALIZATION
class SingleTonOne{
	private final int value ; 
	private final String name ;
	private static SingleTonOne instance ;
	private SingleTonOne(String name , int value) {
		this.value = value ;
		this.name = name ; 
	}
	public static synchronized SingleTonOne getObject(String name , int value) {
		if(instance == null) {
			return new SingleTonOne(name , value);
		}
		return instance;
	}
}

// TYPE TWO - EAGER INITIALIZATION
class SingleTonTwo{
	private int value ; 
	private String name ;
	private static SingleTonTwo instance  = new SingleTonTwo("Default" , 0);
	private SingleTonTwo(String name , int value) {
		this.value = value ;
		this.name = name ; 
	}
	public static synchronized SingleTonTwo getObject(String name , int value) {
		return instance;
	}
}


// SOLVING CLONABLE ISSUE 
class SingleTonThree implements Cloneable{
	private int value ; 
	private String name ;
	
	private static SingleTonThree instance  = new SingleTonThree("Default" , 0);
	
	private SingleTonThree(String name , int value) {
		this.value = value ;
		this.name = name ; 
	}
	
	public static synchronized SingleTonThree getObject(String name , int value) {
		return instance;
	}
	
	@Override
    protected SingleTonThree clone() throws CloneNotSupportedException {
        return instance;
        // throw new CloneNotSupportedException(); 
    }
}
public class SingleTonClass {
	public static void main(String[] args) {
		
	}
}

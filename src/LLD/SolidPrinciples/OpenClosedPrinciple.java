package LLD.SolidPrinciples;

// not open closed , need to change the funcationality

class Invoide{
    public String user;

    Invoide(String user){
        this.user = user;
    }

    public int getDiscount(String user){
        if(this.user.equals("NORMAL")){
            return 5;
        }
        if(this.user.equals("VIP")){
            return 10;
        }
        else{
            return 0;
        }
    }
}

// in above code we need to make changes for all changes
// we can fix this

interface Shape{
    int calculateArea();
}
class Rectangle1 implements  Shape{
	int length;
	int breadth ;
	Rectangle1(int length , int breadth){
		this.length = length;
		this.breadth = breadth; 
	}
	@Override
	public int calculateArea() {
		return this.length * this.breadth;
	}
 
}
class Square1 implements  Shape{

	int length ;
	
	Square1(int length){
		this.length = length;
	}
	public int calculateArea() {
		return this.length * this.length;
	}
}

class Area{
	Shape shape ;
	
	Area(	Shape shape ){
		this.shape = shape;
	}
    
    int getArea(){
        return this.shape.calculateArea();
    }
}

public class OpenClosedPrinciple {
    public static void main(String[] args) {
    

    }
}

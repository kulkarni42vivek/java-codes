package LLD.SolidPrinciples;

class Rectangle{
	protected int width;
    protected int height;

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getArea() {
        return width * height;
    }
}
class Square extends Rectangle{

	@Override
    public void setWidth(int width) {
        this.width = width;
        this.height = width; // Forces height to match width
    }

    @Override
    public void setHeight(int height) {
        this.width = height; // Forces width to match height
        this.height = height;
    }
}

class Bird{
    public void fly() throws Exception {
        System.out.println("flying");
    }
}
class Penguin extends Bird{
    public void fly() throws Exception {
        throw new Exception("penguin cannot fly");
    }
}

interface flyable{
    public void fly();
}
class Birds implements flyable{

    @Override
    public void fly() {
        System.out.println("bird is flying");
    }
}

public class LiskovSubstitutionPrinciple {
	 public static void testArea(Rectangle r) {
	        r.setWidth(5);
	        r.setHeight(4);
	        
	        System.out.println("Expected area: 20, Actual area: " + r.getArea());
	    }
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        testArea(rect); // Prints: Expected area: 20, Actual area: 20

        Rectangle square = new Square();
        testArea(square); // Prints: Expected area: 20, Actual area: 16 (LSP Violated!)
    }
}

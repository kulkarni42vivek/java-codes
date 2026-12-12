package LLD.patterns;


// FACTORY INTERFACE
interface GUIFactory{
	Button createButton();
	TextBox createTextBox();
}

// FACTORY CONCRETE IMPLEMENTATION
class WindowsFactory implements GUIFactory{

	public Button createButton() {
		return new WindowsButton();
	}

	public TextBox createTextBox() {
		return new WindowsTextBox();
	}
}

//FACTORY CONCRETE IMPLEMENTATION
class MacFactory implements GUIFactory{

	public Button createButton() {
		return new MacButton();
	}

	public TextBox createTextBox() {
		return new MacTextBox();
	}
}

class WindowsButton implements Button{

	@Override
	public void renderButton() {
		System.out.println("WINDOWS BUTTON RENDERED");
	}
	
}

class WindowsTextBox implements TextBox{

	@Override
	public void renderTextBox() {
		System.out.println("WINDOWS TEXTBOX RENDERED");
	}
	
}

class MacButton implements Button{

	@Override
	public void renderButton() {
		System.out.println("MAC BUTTON RENDERED");
	}
	
}

class MacTextBox implements TextBox{

	@Override
	public void renderTextBox() {
		System.out.println("MAC TEXTBOX RENDERED");
	}
	
}

interface Button{
	void renderButton();
}
interface TextBox{
	void renderTextBox();
}

public class AbstractFactoryClass {
	public static void main(String[] args) {

	}
}

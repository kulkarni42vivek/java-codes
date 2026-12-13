package LLD.patterns;

interface command{
	void execute();
}

class Light{
	public void lightOn() {
		System.out.println("light on");
	}
	public void ligthOff() {
		System.out.println("light off");
	}
}

class LightOnCommand implements command{
	
	Light light;
	
	LightOnCommand(Light light){
		this.light = light;
	}

	@Override
	public void execute() {
		this.light.lightOn();
	}
	
}

class LightOffCommand implements command{
	
	Light light;
	
	LightOffCommand(Light light){
		this.light = light;
	}

	@Override
	public void execute() {
		this.light.ligthOff();
	}
	
}

class Remote{
	private command comm ;
	Remote( command comm){
		this.comm = comm;
	}
	
	public void doOperation() {
		this.comm.execute();
	}
	public void changeCommand( command comm) {
		this.comm = comm;
	}
}

public class CommandPattern {
	public static void main(String[] args) {
		
		Light light = new Light();
		
		LightOnCommand obj  = new LightOnCommand(light);
		LightOffCommand obj2  = new LightOffCommand(light);
		
		Remote remote = new Remote(obj);
		remote.doOperation();
		
		remote.changeCommand(obj2);
		remote.doOperation();
	}
}

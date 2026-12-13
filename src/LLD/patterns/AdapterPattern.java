package LLD.patterns;

class LegacyFridge{
	public void doCooling() {
		System.out.println("cooling");
	}
	public void isStorageComplete() {
		System.out.println("is complete");
	}
}

interface SmartDevice{
	public void doSmartThings();
}

class FridgeAdapter implements SmartDevice{

	LegacyFridge legacy;
	int humidity; 
	
	public FridgeAdapter(LegacyFridge legacy, int humidity) {
		this.legacy = legacy;
		this.humidity = humidity;
	}
	
	@Override
	public void doSmartThings() {
		System.out.println("DO smart thing");
		if(humidity< 100) {
			legacy.doCooling();
		}
		else {
			System.out.println("Do other thing");
		}
		
	}
	
}

public class AdapterPattern {
	public static void main(String[] args) {
		SmartDevice device = new FridgeAdapter(new LegacyFridge(), 50);
		device.doSmartThings();
	}
}

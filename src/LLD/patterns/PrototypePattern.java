package LLD.patterns;

interface Prototype{
	Prototype clone();
}

class Address{
	@Override
	public String toString() {
		return "Address [string=" + string + "]";
	}

	String string;

	public String getString() {
		return string;
	}

	public void setString(String string) {
		this.string = string;
	}

	public Address(String string) {
		super();
		this.string = string;
	}
}

class Character implements Prototype{
	
	public int id ;
	public String usage;
	Address address;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUsage() {
		return usage;
	}

	public void setUsage(String usage) {
		this.usage = usage;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	Character(int id , String usage,Address address){
		this.id = id ;
		this.usage= usage;
		this.address = address;
	}
	
	public Character clone() {
		return new Character(this.id, this.usage, this.address);
	}

	@Override
	public String toString() {
		return "Character [id=" + id + ", usage=" + usage + ", address=" + address + "]";
	}

	
	

}

class CharacterFactory{
	Character character; 
	
	CharacterFactory(){
		character =  new Character(0, null, new Address("test"));
	}
	
	public Character createCharacterWithUsage(String value) {
		Character cloned = character.clone();
		cloned.setUsage(value);
		return cloned;
	}
}

public class PrototypePattern {
	public static void main(String[] args)  {
		CharacterFactory factory = new CharacterFactory();
		Character ch = factory.createCharacterWithUsage("test");
		Character ch2 = factory.createCharacterWithUsage("asdf");
		ch.getAddress().setString("ges");
		
		System.out.println(ch);
		System.out.println(ch2);
	}
}

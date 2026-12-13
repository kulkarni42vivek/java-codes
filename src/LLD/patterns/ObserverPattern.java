package LLD.patterns;

import java.util.ArrayList;
import java.util.List;

// This is behavioural design pattern 
// when there is change in one object then observers gets event 


interface Observer{
	void getEvent(String msg);
}
interface Subject{
	void subscribe(Observer observer);
	void unsubscribe(Observer observer);
	void notifyObservers();
}

class Youtube implements Subject{

	List<Observer> list  = new ArrayList<>();
	String video;
	
	@Override
	public void subscribe(Observer observer) {
		list.add(observer);
	}

	@Override
	public void unsubscribe(Observer observer) {
		list.remove(observer);
	}

	@Override
	public void notifyObservers() {
		for(Observer obj : list) {
			obj.getEvent(this.video);
		}
	}
	
	public void uploadVideo(String video) {
		this.video = video;
		System.out.println("VIDEO ADDED --> " + this.video);
		this.notifyObservers();
	}
}

class Subscriber implements Observer{

	@Override
	public void getEvent(String msg) {
		System.out.println("RECEIVED --> " + msg);
	}
	
}

public class ObserverPattern {
	public static void main(String[] args) {
		Youtube obj = new Youtube();
		Subscriber sub1 = new Subscriber();
		Subscriber sub2 = new Subscriber();
		obj.subscribe(sub1);
		obj.subscribe(sub2);
		obj.uploadVideo("video 1 ");
		
		obj.uploadVideo("VIDEO 2 ");
	}
}

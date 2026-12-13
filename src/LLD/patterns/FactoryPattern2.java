package LLD.patterns;

interface Notification {
	public void notifyMsg(String msg);
}

class EmailNotification implements Notification{

	public EmailNotification() {
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void notifyMsg(String msg) {
		
	}
	
}

class SmsNotification implements Notification{

	public SmsNotification() {
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void notifyMsg(String msg) {
		// TODO Auto-generated method stub
		
	}
	
}

interface factory{
	Notification createNotifcationObj();
}

class SmsNotifyFactory implements factory{

	@Override
	public Notification createNotifcationObj() {
		return new SmsNotification();
	}
	
}

class EmailNotifyFactory implements factory{
	@Override
	public Notification createNotifcationObj() {
		return new EmailNotification();
	}
}


public class FactoryPattern2 {
	public static void main(String[] args) {
		
	}
}

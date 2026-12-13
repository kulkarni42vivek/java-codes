package LLD.SolidPrinciples;

interface NotificationService {
	void sendNotification(String message);
}

interface LoggingService {
	void logMessage(String message);

	void logError(String error);
}

class EmailNotifier implements NotificationService {
	@Override
	public void sendNotification(String message) {
		// Email specific implementation
	}
}

class SMSNotifier implements NotificationService {
	@Override
	public void sendNotification(String message) {
		// SMS specific implementation
	}
}

class PushNotifier implements NotificationService {
	@Override
	public void sendNotification(String message) {
		// Push notification specific implementation
	}
}

class DatabaseLogger implements LoggingService {
	@Override
	public void logMessage(String message) {
		// Database logging implementation
	}

	@Override
	public void logError(String error) {
		// Error logging implementation
	}
}

class OrderService {
	private final NotificationService notificationService;
	private final LoggingService loggingService;

	// Constructor injection of dependencies
	public OrderService(NotificationService notificationService, LoggingService loggingService) {
		this.notificationService = notificationService;
		this.loggingService = loggingService;
	}

	public void placeOrder() {
		try {

			notificationService.sendNotification("Order #placed successfully");
			// Log success
			loggingService.logMessage("Order processed successfully: ");

		} catch (Exception e) {
			loggingService.logError("Error processing order:  - " + e.getMessage());
			throw e;
		}
	}
}
// breaking principle
public class DependencyInjection {
	public static void main(String[] args) {
		// it states that hight level module should not depend on low level module .
		// both should depend on the abstractions

		// second principle -> abstractions should not depend on the details . details
		// should depend on
		// the abstractions

	}
}

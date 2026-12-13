package LLD.patterns;

final class Logger {
	
	private static Logger logger  = null ;
	
	private Logger(String msg) {
		System.out.print(" logger defined " + msg);
	}
	
	public static synchronized Logger getLogger(String msg) {
		if(logger == null) {
			logger =  new Logger(msg);
			return logger;
		}
		return logger;
	}
}

public class SingleTonClass2 {
	public static void main(String[] args) {
		
	}
}

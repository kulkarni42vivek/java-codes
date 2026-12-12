package LLD.patterns;

import java.util.Objects;

class ChromeClass{
	private String windowId ;
	private String windowName;
	private int windowTimeout;
	public String getWindowId() {
		return windowId;
	}
	
	public String getWindowName() {
		return windowName;
	}
	
	public int getWindowTimeout() {
		return windowTimeout;
	}
	
	
	@Override
	public String toString() {
		return "ChromeClass [windowId=" + windowId + ", windowName=" + windowName + ", windowTimeout=" + windowTimeout
				+ "]";
	}
	
	// PRIVATE COPY CONSTRUCTOR
	private ChromeClass(ChromeBuilder builder) {
		this.windowId = builder.windowId;
		this.windowName = builder.windowName;
		this.windowTimeout = builder.windowTimeout;
	}
	
	static class ChromeBuilder{
		private String windowId ;
		private String windowName;
		private int windowTimeout;
	
		public ChromeBuilder setWindowId(String windowId) {
			this.windowId = windowId;
			return this;
		}
	
		public ChromeBuilder setWindowName(String windowName) {
			this.windowName = windowName;
			return this;
		}
	
		public ChromeBuilder setWindowTimeout(int windowTimeout) {
			this.windowTimeout = windowTimeout;
			return this;
		}
		
		public ChromeClass build() {
			return new ChromeClass(this);
		}
		
		
	}
	
}


public class BuilderPattern {
	public static void main(String[] args) {
		ChromeClass obj = new ChromeClass.ChromeBuilder()
				.setWindowId("test")
				.setWindowName("one")
				.setWindowTimeout(10)
				.build();
	}
}

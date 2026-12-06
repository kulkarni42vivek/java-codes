package LLD.patterns;

import java.util.Objects;

class ChromeClass{
	private String windowId ;
	private String windowName;
	private int windowTimeout;
	public String getWindowId() {
		return windowId;
	}
	public void setWindowId(String windowId) {
		this.windowId = windowId;
	}
	public String getWindowName() {
		return windowName;
	}
	public void setWindowName(String windowName) {
		this.windowName = windowName;
	}
	public int getWindowTimeout() {
		return windowTimeout;
	}
	public void setWindowTimeout(int windowTimeout) {
		this.windowTimeout = windowTimeout;
	}
	@Override
	public int hashCode() {
		return Objects.hash(windowId, windowName, Integer.valueOf(windowTimeout));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ChromeClass other = (ChromeClass) obj;
		return Objects.equals(windowId, other.windowId) && Objects.equals(windowName, other.windowName)
				&& windowTimeout == other.windowTimeout;
	}
	@Override
	public String toString() {
		return "ChromeClass [windowId=" + windowId + ", windowName=" + windowName + ", windowTimeout=" + windowTimeout
				+ "]";
	}
	
}

class ChromeObjectBuilder{
	private String windowId;
	private String windowName;
	private int winodwTimeout;;
	

	public ChromeObjectBuilder setWindowId(String windowId) {
		this.windowId = windowId;
		return this;
	}

	public ChromeObjectBuilder setWindowName(String windowName) {
		this.windowName = windowName;
		return this;
	}

	public ChromeObjectBuilder setWinodwTimeout(int winodwTimeout) {
		this.winodwTimeout = winodwTimeout;
		return this;
	}


	public ChromeClass build() {
		ChromeClass obj = new ChromeClass();
		obj.setWindowId(this.windowId);
		obj.setWindowName(this.windowName);
		obj.setWindowTimeout(this.winodwTimeout);
		
		return obj;
	}
}


public class BuilderPattern {
	public static void main(String[] args) {
		ChromeClass obj = new ChromeObjectBuilder()
			.setWindowId("one")
			.setWinodwTimeout(0)
			.setWindowName("win1")
			.build();
	}
}

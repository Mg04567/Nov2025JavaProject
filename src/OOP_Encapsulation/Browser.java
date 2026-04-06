package OOP_Encapsulation;

public class Browser {

	public void launchBrowser() {
		System.out.println("launhing browser");
		checkBrowserAvailable();
		checkBrowserCompatibility();
		checkBrowserAvailable();
	}
	
	private void checkBrowserVersion() {
		System.out.println("Browser version");
	}
	
	
	private void checkBrowserCompatibility() {
	System.out.println("Browser Compatibility");
	}

	private void checkBrowserAvailable() {
	System.out.println("Browser availability");	
	
	}
}

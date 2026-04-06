package OOP_Abstract;

public class SafariDriver implements WebDriver {

	public SafariDriver() {
		System.out.println("Launch SafariDriver Browser");
	}
	
	@Override
	public void findElelement(String locator) {
		System.out.println("Find the elements using: "  + locator);
		
	}

	@Override
	public void findElements(String locator) {
		System.out.println("Find the elements using: "  + locator);
		
	}

	@Override
	public void get(String url) {
		System.out.println("Enter the URL:" + url);
		
	}

	@Override
	public String getTitle() {
		String title ="Amazon Homepage";
		return title;
	}

	@Override
	public void click(String element) {
		System.out.println("Click on the element : " + element);
		
	}

	@Override
	public void sendKeys(String element, String value) {
		System.out.println("send keys" +value  + " into " + element );
		
	}

	@Override
	public void quit() {
		System.out.println("Quit Browser");
		
	}
}

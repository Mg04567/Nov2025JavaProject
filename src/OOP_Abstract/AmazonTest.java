package OOP_Abstract;

import ExceptionHandling.MyException;

public class AmazonTest {
	static WebDriver driver;


	public static void main(String[] args) {
		//ChromeDriver driver=new ChromeDriver();  //This will launch the default Constructor.
		 
		//FirefoxDriver driver=new FirefoxDriver();   //This can be used for different browsers.
		//SafariDriver driver=new SafariDriver();	//Instead of commenting for different browsers we can use TopCasting
		//EdgeDriver driver=new EdgeDriver();
		
		// WebDriver driver = new ChromeDriver();  //We are  breaking the statement here and declaring driver object as static at class
													//declaration
		
		String browser="opera";						//When we put opera browser, since the browser is defined, value of driver willbe
													//default value which is null for Interfaces which is Non primitive data types.
		
		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver=new ChromeDriver(); 
			break;
		case "firefox":
			driver=new FirefoxDriver(); 
			break;
		case "edge":
			driver=new EdgeDriver(); 
			break;	
		case "safari":
			driver=new SafariDriver(); 
			break;	
		default:
			System.out.println("Please pass the correct Browser:"  + browser);
			throw new MyException("Invalid Browser");  //Here we are passing our own custom Exception by using the MyException Class
									//in Exception handling package using throw keyword, Instead of getting the Null Pointer exception
									//we can use this for passing a better messg.
			//break;
		}
		
		
		driver.get("https://www.amazon.com");

		String title=driver.getTitle();
		System.out.println(title);
		
		driver.findElelement("emailId");
		driver.sendKeys("emailId", "shilpa@gmail.com");
		
		driver.findElelement("password");
		driver.sendKeys("password", "shilpa123");
		
		driver.findElelement("LoginBtn");
		driver.click("LoginBtn");
		
		driver.quit();
	}

}

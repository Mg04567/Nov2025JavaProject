package OOP_Abstract;

public class LoginPage extends Page{

	public LoginPage() {
		System.out.println("LoginPage------Default Construtor");
	}
	
	public LoginPage(int a) {
		System.out.println("LoginPage------One parameter Construtor");
	}
	
	@Override
	public void title() {
		System.out.println("LoginPage-------Title");
		
	}

	@Override
	public void URL() {
		System.out.println("LoginPage-------URL");
		
	}

	public void loadingTime() {
		System.out.println("LoginPage----loading time : 2 secs");
	}
	
	public 	void login() {
		System.out.println("Login to app");
	}
}

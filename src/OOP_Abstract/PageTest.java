package OOP_Abstract;

public class PageTest {

	public static void main(String[] args) {
		LoginPage lp=new LoginPage(10);
		
		lp.title();
		lp.URL();
		lp.loadingTime();
		LoginPage.logo();
lp.login();

//Page p=new Page();  We cannot create objects for Abstract Methods.

Page p=new LoginPage(); //TopCasting can be done, child class object an be referred by 
					//Abstract Parent class reference variable

p.title();
p.loadingTime();
Page.logo();

	}

}

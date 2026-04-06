package OOP_Abstract;

public abstract class Page {
	
	public Page() {
		System.out.println("Page Default Construtor");
		}
	
	public Page(int a) {
		System.out.println("Page One Parameter Constructor");
	}
	
	public Page(int a, int b) {
		System.out.println("Page Two Parameter Constructor");
	}
	
	public abstract void title();
	
	public abstract void URL();
	
	public void loadingTime() {
		System.out.println("Page----loading time : 10 secs");
	}
	
	public static void logo() {
		System.out.println("Page ----Logo");
	}

}

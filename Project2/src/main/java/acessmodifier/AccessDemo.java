package acessmodifier;

public class AccessDemo {
	private int data=40;
	
	private void display() {
		System.out.println("hello");
	}
	protected void show() {
		System.out.println("hai");
	}
    
	void msg() {
		System.out.println("default checking");
	}
	public static void main(String[] args) {
		AccessDemo pd=new AccessDemo();
		pd.display();
		pd.msg();
		

	}

}

package constructor;

public class Test {
	public void print() {
		System.out.println("my name is binni");
		this.show();
	}
    
	public void display() {
		System.out.println("obsqura");
		this.print();
	}
	public void show() {
		System.out.println("mock exam");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Test tes=new Test();
         tes.display();
         
	}

}

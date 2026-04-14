package inheritance;

public class Manager  extends Employee{
	void managerDetails() {
		System.out.println("work Schedule");
		System.out.println("Employee id:"+  empid);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager ma=new Manager();
		ma.managerDetails();
		ma.work();

	}

}

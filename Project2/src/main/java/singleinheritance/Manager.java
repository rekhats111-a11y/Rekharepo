package singleinheritance;

public class Manager  extends Employee{
void managerDetails() {
	System.out.println("employee details"+empid);
}
	public static void main(String[] args) {
	Manager ma =new Manager();
 ma.managerDetails();
 ma.work();

	}

}

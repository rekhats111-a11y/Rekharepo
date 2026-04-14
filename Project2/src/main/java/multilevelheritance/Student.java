package multilevelheritance;



public class Student extends Deparment {
	int stuId =1234;
	void issueId() {
		System.out.println(clgId);
		System.out.println(deptId);
		System.out.println(stuId);
		
	}

	public static void main(String[] args) {
		Student stu=new Student();
		stu.issueId();

	}

}

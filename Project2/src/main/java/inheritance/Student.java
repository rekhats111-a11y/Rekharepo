package inheritance;

public class Student extends Department{
	int stuId= 25;
	void issueId() {
		System.out.println(clgid);
		System.out.println(deptid);
		System.out.println(stuId);
	}

	public static void main(String[] args) {
		Student stu=new Student();
		stu.issueId();

	}

}

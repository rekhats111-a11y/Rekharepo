package constructor;

public class Student {
	String name;
	int age;
	Student(){
		
	}
	Student(String name1,int age1){
		name=name1;
		age=age1;
	}
 public void dispay() {
	 System.out.println(name);
	 System.out.println(age);
	 
 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student stu=new Student("anu",7);
		stu.dispay();
		
		Student stu2=new Student("vinu",7);
		stu2.dispay();
		
		Student stu3=new Student();
		stu3.dispay();

 
	}

}

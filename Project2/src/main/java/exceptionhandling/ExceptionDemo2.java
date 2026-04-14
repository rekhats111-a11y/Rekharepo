package exceptionhandling;

public class ExceptionDemo2 {
 static void checkAge(int age)throws InvalidAgeException {
	 if(age<18) {
		 throw new InvalidAgeException("age is less than 18");
	 }
	 else {
		 System.out.println("eligible to vote");
	 }
 }
	public static void main(String[] args) {
		try {
			checkAge(10);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		
		System.out.println("program continues");
	}

}

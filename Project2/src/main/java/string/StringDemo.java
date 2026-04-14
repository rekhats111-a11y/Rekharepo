package string;

public class StringDemo {

	public static void main(String[] args) {
		String name="bibina";
		String name2="bibina";
		String str="java";
		String str2="java programming";
		String a="apple";
		String b="ball";
		
		String name3=new String("bibina");
	System.out.println(name.length());
	System.out.println(str.trim());
	System.out.println(str.toUpperCase());
	System.out.println(str.toLowerCase());
	System.out.println(str.charAt(1));
	System.out.println(str.concat(str2));
	System.out.println(str2.substring(5));
	System.out.println(str2.substring(1,4));
	System.out.println(str2.contains("pro"));
	System.out.println(str2.replace("java","python"));
	System.out.print(name.equals(name2));
	System.out.println(name.equalsIgnoreCase(name2));
	System.out.println(name==name3);
	System.out.println(name==name2);
	System.out.println(a.compareTo(b));

	}

}

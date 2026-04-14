package acessmodifier2;

import acessmodifier.AccessDemo;

public class ChildDemo extends AccessDemo{

	public static void main(String[] args) {
		AccessDemo ad= new AccessDemo();
		ChildDemo ch=new ChildDemo();
        ch.show();
        //ch.msg();
	}

}

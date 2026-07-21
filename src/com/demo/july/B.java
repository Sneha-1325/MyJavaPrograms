package com.demo.july;

public class B {
	int x=10;
	int y;
	static int z;
	public B() {
		y=20;
		z=30;
		System.out.println("constructor B");
	}
	static
	{
		z=40;
	}
	public static void main(String[] args) {
	System.out.println("main start");
	System.out.println(z);
	B b=new B();
	System.out.println(b.x);
	System.out.println(b.y);
	System.out.println(b.z);
	System.out.println(B.z);
	System.out.println("main end");
	

	}

}

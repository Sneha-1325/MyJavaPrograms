package com.demo.july;

public class A {
	int x=10;
	public A()
	{
		System.out.println("Constructor "+x);
	}
	{
		System.out.println("non-static block");
	}
	static
	{
		System.out.println("static block");
	}
	public static void main(String[] args) {
		System.out.println("main start");
		A a=new A();
		System.out.println(a.x);
		System.out.println("main end");
		
		
	}

}

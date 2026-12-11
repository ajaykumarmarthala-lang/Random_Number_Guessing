package com.random;

interface A {
//	private void di() {
//		System.out.println("A");
//	}
//	default void d() {
//		di();
//		System.out.println("in A");
//	}

	void h();
}

interface B {
//	private void di() {
//		System.out.println("B");
//	}
//	default void dh() {
//		di();
//		System.out.println("In B");
//	}
	void b();
}

class C implements A, B {

	@Override
	public void b() {
		System.out.println("Interface A");
	}

	@Override
	public void h() {
		System.out.println("Interface B");
	}
//	public void di() {
//		System.out.println("C");
//	}
}
// class InvalidAgeEx extends Exception {
//	InvalidAgeEx(String me){
//		super(me);
//	}

//	String name;
//	Address address;
//
//	public Student() {
//	}
//
//	public Student(String name, Address address) {
//		this.name = name;
//		this.addrees = address;
//	}
//
//// @Override / protected Object clone() throws CloneNotSupportedException { /
/// return super.clone(); / }
//	

//	
//}
//
//class Address {
//	String city;
//
//	Address(String city) {
//		this.city = city;
//	}
//}
//
public class Cl {

//	 {
	////		System.out.println("Static");
//		Cl c = new Cl();
//
//	}s
//	static void checkAge(int age) throws InvalidAgeEx {
//		if(age<18) {
//			throw new InvalidAgeEx("Enter valid age");
//		}
//		System.out.println("You ");
//	}

	public static void main(String[] args) {
		System.out.println("main");
		C c = new C();
		c.b();
		c.h();
//		C c = new C();
//		c.d();
//		c.dh();
//		A.di();
//		B.di();
//		int[] arr = new int[1234567890];
//		System.out.println(arr);
//		int age=16;
//		try {
//			checkAge(age);
//		}catch(InvalidAgeEx e) {
//			System.out.println("sjakl");
//		}
//		Cl c = new Cl();
//		System.out.println("end");
//		Address a = new Address("Hyd");
//		Student s = new Student("Ajay",a);
//		System.out.println(a.city);
//		System.out.println(s.name);
//		System.out.println(s.addrees.city);
//		System.out.println("--------------------------");
		//// Student s1=(Student)s.clone(); / s1.addrees.city="Bng"; /
		/// System.out.println(s.addrees.city); / System.out.println(s1.addrees.city);

	}

}

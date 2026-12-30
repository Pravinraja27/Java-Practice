package inheritance;

class animal{
	void eat() {
		System.out.println("It is eating");
	}
}

class dog extends animal{
	void bark() {
		System.out.println("It is barking");
	}
}

public class SIngle_inheritance {

	public static void main(String[] args) {
		dog d1=new dog();
		d1.bark();
		d1.eat();

	}

}

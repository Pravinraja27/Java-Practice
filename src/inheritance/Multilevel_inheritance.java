package inheritance;

class Animal {
	void eat() {
		System.out.println("It is eating");
	}
}

class Dog extends Animal{
	void bark() {
		System.out.println("It is barking");
	}
}

class Puppy extends Dog {
	void weep() {
		System.out.println("It is weeping");
	}
}

public class Multilevel_inheritance {

	public static void main(String[] args) {
		Puppy p1=new Puppy();
		p1.eat();
		p1.bark();
		p1.weep();

	}

}

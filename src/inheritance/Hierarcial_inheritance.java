package inheritance;

class Animalpark{
	void eat() {
		System.out.println("It is eating");
	}
}
class Dog1 extends Animalpark{
	void barks() {
		System.out.println("It is Barking");
	}
}

class Cat1 extends Animalpark {
	void meow() {
		System.out.println("It is meowing");
	}
}

public class Hierarcial_inheritance {

	public static void main(String[] args) {
		
		Dog1 d1=new Dog1();
		Cat1 c1=new Cat1();
		d1.eat();
		d1.barks();
		c1.eat();
		c1.meow();
	}

}

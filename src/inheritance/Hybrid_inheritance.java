package inheritance;

class AnimalHy{
	void eat() {
		System.out.println("The animal is eating");
	}
}
class DogHy extends AnimalHy{
	void barks() {
		System.out.println("It is Barking");
	}
}

class CatHy extends AnimalHy{
	void meow() {
		System.out.println("It is meowing");
	}
}
class PuppyHy extends DogHy{
	void weep() {
		System.out.println("It is weeping");
	}	
}


public class Hybrid_inheritance {

	public static void main(String[] args) {
		CatHy c1=new CatHy();
		PuppyHy p1=new PuppyHy();
		

	}

}

package classes_objects;

class Stud{
	int id;
	String name;
	Stud(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("Id : "+id);
		System.out.println("Name : "+name);
	}
}
public class Parametrized_constractor {
	
	public static void main(String[] args) {
		
		Stud s1=new Stud(101,"Arun");
		Stud s2=new Stud(102,"Prakash");
		s1.display();
		s2.display();

	}

}

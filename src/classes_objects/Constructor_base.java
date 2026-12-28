package classes_objects;

class Students{
	int id;
	String name;
	
	Students(){
		id=101;
		name="Pravin";
	}
	
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}
public class Constructor_base {

	public static void main(String[] args) {
		Students s1=new Students();
		s1.display();
	}

}

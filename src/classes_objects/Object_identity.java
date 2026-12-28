package classes_objects;

class Student{
	int id;
	String name;
}

public class Object_identity {

	public static void main(String[] args) {
		Student s1=new Student();
		Student s2=new Student();
		s1.id=101;
		s1.name="Pravin";
		s2.id=102;
		s2.name="Kevin";
		

	}

}

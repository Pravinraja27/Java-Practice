package encapsulation;

class Student3{
	int rollNo;
	String name;
	static String college="Kite";
	Student3(int rollNo,String name){
		 this.rollNo=rollNo;
		 this.name=name;
	 }
	 void display() {
		 System.out.println(rollNo);
		 System.out.println(name);
		 System.out.println(college);
	 }
}
public class Static_members {

	public static void main(String[] args) {
		Student3 s1=new Student3(2,"Priya");
		Student3 s2=new Student3(3,"Abi");
		s1.display();
		s2.display();

	}

}
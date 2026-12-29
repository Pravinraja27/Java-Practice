package encapsulation;

class Student{
	private int rollNo;
	private String name;
	
	public void setdata(int r,String n) {
		rollNo=r;
		name=n;
	}
	public void display() {
		System.out.println("Roll No :"+rollNo);
		System.out.println("Name :"+name);
	}
}

public class Set_data {

	public static void main(String[] args) {
		Student s1=new Student();
		s1.setdata(213, "Pravin");
		s1.display();
	}

}

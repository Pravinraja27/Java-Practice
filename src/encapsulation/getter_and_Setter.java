package encapsulation;

class Students{
	private int age;
	
	public void setage(int age) {
		this.age=age;
	}
	public int getage() {
		return age;
	}
}

public class getter_and_Setter {

	public static void main(String[] args) {
		
		Students s1=new Students();
		s1.setage(18);
		System.out.println(s1.getage());
	}

}

package encapsulation;

class Cars{
	static int wheel=4;
	private String brand;
	private String model;
	
	public void getdata(String brand,String model) {
		this.brand=brand;
		this.model=model;
	}
}

public class Car_with_static {

	public static void main(String[] args) {
		Cars c1=new Cars();
		c1.getdata("BMW", "Class 5");
		
		

	}

}

package classes_objects;

class Cab{
	int num;
	String brand;
	int speed;
	
	Cab(){
		num=0;
		brand="Unknown";
		speed=0;
	}
	Cab(int i,String n){
		num=i;
		brand=n;
		speed=0;
	}
	Cab(int i,String n,int s){
		num=i;
		brand=n;
		speed=s;
	}
	void Display() {
		System.out.println("Number : "+num);
		System.out.println("Brand : "+brand);
		System.out.println("Speed : "+speed);
		System.out.println();
	}
}
public class Constructor_overloading {

	public static void main(String[] args) {
		
		Cab c1=new Cab();
		Cab c2=new Cab(5855,"Suzuki");
		Cab c3=new Cab(1729,"Jupiter",60);
		
		c1.Display();
		c2.Display();
		c3.Display();

	}

}

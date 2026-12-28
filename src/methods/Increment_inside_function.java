package methods;

public class Increment_inside_function {
	
	public static void change(int x) {
		x++;
		System.out.println("The value in inside function : "+x);
	}

	public static void main(String[] args) {
		int a=10;
		change(a);
		System.out.println("The Value in main function : "+a);
	}


}

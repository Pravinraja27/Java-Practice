package methods;

public class Parameter_passing {
	
	public static void change(int x) {
		x=100;
		System.out.println("The value in inside function : "+x);
	}

	public static void main(String[] args) {
		int a=10;
		int b=20;
		change(a);
		System.out.println("The Value in main function : "+a);
	}

}

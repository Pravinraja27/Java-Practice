package methods;

public class Method_overloading {
	
	static int largest_of_two(int a,int b) {
		if(a>b) {
			return a;
		}else {
			return b;
		}
	}
	
	static int largest_of_two(int a,int b,int c) {
		if(a>b && a>c) {
			return a;
		}else if(b>c){
			return b;
		}else {
			return c;
		}
	}

	public static void main(String[] args) {
		System.out.println(largest_of_two(10,20));
		System.out.println(largest_of_two(5,10,45));

	}

}

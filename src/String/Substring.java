package String;

public class Substring {

	public static void main(String[] args) {
		String str1="Welcome to Programming";
		System.out.println(str1.charAt(0));
		System.out.println(str1.substring(3));
		System.out.println(str1.substring(0,7));
		System.out.println(str1.indexOf("c"));
		String result=str1.substring(0,7);
		System.out.println("The result String : "+result);
	}

}

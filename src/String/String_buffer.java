package String;

public class String_buffer {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Java ");
		sb.append(" Programming");
		sb.insert(5,"Language");
		System.out.println(sb);
	}

}

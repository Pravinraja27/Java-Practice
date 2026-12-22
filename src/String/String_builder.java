package String;

public class String_builder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        // Chaining methods
        sb.append(" World")
          .insert(5, ",")
          .replace(7, 12, "Java");

        System.out.println(sb.toString()); // Output: Hello, Java

        sb.reverse();
        System.out.println(sb.toString()); // Output: avaJ ,olleH
    }
}

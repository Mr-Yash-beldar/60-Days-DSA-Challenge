import java.util.*;

public class Assignment2 {
    public static void main(String[] args) {
        Stack<Character> s = new Stack<>();

        String st = "DADA";

        for (int i = 0; i < st.length(); i++) {
            s.push(st.charAt(i));

        }
        StringBuilder sb = new StringBuilder();
        while (!s.isEmpty()) {
            sb.append(s.pop());
        }
        System.out.println(sb);
    }
}
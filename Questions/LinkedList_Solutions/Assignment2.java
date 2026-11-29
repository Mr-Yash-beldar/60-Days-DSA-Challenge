import java.util.*;

public class Assignment2 {
    public static void main(String args[]) {
        LinkedList<String> list = new LinkedList<>();
        list.add("Rahul");
        list.add("Amit");
        list.add("Priya");
        list.add("Sneha");

        list.add(0, "Akash");
        list.add(list.size(), "Yash");

        list.remove(String.valueOf("Amit"));
        System.out.println(list);

    }
}

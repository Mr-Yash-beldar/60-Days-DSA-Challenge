import java.util.*;

public class Assignment4 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.add("A");
        list.add("H");
        list.add("C");
        list.add("S");
        list.add("HA");

        list.add(0, "3AC");
        list.add(list.size(), "SA");
        System.out.println(list);

        list.remove(1);
        System.out.println(list);

    }

}

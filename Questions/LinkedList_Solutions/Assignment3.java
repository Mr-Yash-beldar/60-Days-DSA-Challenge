import java.util.*;

public class Assignment3 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.add("1. Bhaiya Mere Rakhi Ke Bandhan Ko");
        list.add("2. Dil Tu Jan Tu");
        list.add("3. Mere ho");
        list.add("4. Alfaaz");
        list.add("5. Tere liye mandir jau");

        Iterator<String> it = list.descendingIterator();

        while (it.hasNext()) {
            System.out.println(it.next());

        }

    }

}

package java8Demo;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class lambda {
    public static void main(String[] args) {

        // ()->{
        //     System.out.println("HIIIII");
        //     System.out.println("HELLO");
        // }

        List<String> names = Arrays.asList("Zack", "Alice", "Charlie");
        Collections.sort(names, (a, b) -> a.compareTo(b)); // Ascending


    }
}

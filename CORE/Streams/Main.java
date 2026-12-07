package Streams;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        List<Integer> l1 = new ArrayList<>(); 
        
        l1.add(100);
        l1.add(4884);
        l1.add(23);
        l1.add(200);
        l1.add(2030);

        l1.stream().forEach(System.out::println);

    }
}

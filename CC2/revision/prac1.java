package CC2.revision;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Deque;
import java.util.ArrayDeque;
import  java.util.ArrayList;

public class prac1 {
    public static void main(String[] args){

        int[] arr1 = {1,2, 2, 3, 4};
        int[] arr2 = {2, 2, 4, 4};

        Map<Integer, Integer> hashMap1 =  new HashMap<>();

        for(int i = 0; i < arr1.length; i++)
        {
            hashMap1.put(arr1[i], hashMap1.getOrDefault(arr1[i], 0) + 1);
        }

        ArrayList<Integer> arrayList1 = new ArrayList<>();

        // Reverse a string using Deque

        String str1 = "hellooooo wohoo";

        Deque<String> dq = new ArrayDeque<>();

        StringBuilder stringBuilder = new StringBuilder(str1);
        stringBuilder.reverse();

        for(char c: stringBuilder)
        {
            
        }

    } 
}

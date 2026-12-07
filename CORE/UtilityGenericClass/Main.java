package UtilityGenericClass;
import java.util.*;

// this is a generic class, matlab parameter ka datatype kuch bhi ho sakta
class Utility <T>{

    // T is type parameter,runtime pe koi sa bhi type ka datatype aa skta, dynamic datatype basically
    // generic class ke liye.. 
    // <> : this is diamond operator

    T value1;
    T a;
    T b;

    // this is generic method
    void print(T value){
        this.value1 = value;
        System.out.println(value1);
    }

    // sum using generic class
    int sum (T a, T b;){
        this.a = a;
        this.b = b;

        return a+b;
    }
}
public class Main {
    public static void main(String[] args) {
        
        Utility u1 = new Utility();

        u1.print(100);

        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        Utility u2 = new Utility();

        System.out.println(u2.sum(a, b));

    }
}

package lambda;

interface Practice{
    public abstract int multiply(int a, int b);
}

// class Child implements  Practice{

//     @Override 
//     public int multiply(int a, int b){
//         return a*b;
//     }
// }

public class Main{
    public static void main(String[] args) {
        
        Practice s1 = (x,y) -> x*y;

        System.out.println(s1.multiply(5,4));
    }
}

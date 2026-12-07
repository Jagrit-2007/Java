package ExceptionHandling;

class cantBeZeroException extends Exception{
    public cantBeZeroException(String message){
        super(message);
    }
}

public class Main1 {

    static void divide(int num1, int num2) throws Exception{

        if( num2 == 0)
        {
            throw new cantBeZeroException("A number can't be divided by zero!");
        }
        else
        {
            System.out.println(num1/num2);
        }

    }
    public static void main(String[] args) throws Exception {
        
        int num1 = 100;
        int num2 = 0;

        try
        {
            divide(num1, num2);
        }
        catch(cantBeZeroException e){
            System.out.println(e.getMessage());
        }
    }   
}
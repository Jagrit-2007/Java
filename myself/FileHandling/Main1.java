package FileHandling;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main1 {
    
    public static void main(String[] args) {
        
        try(FileWriter fileWriter = new FileWriter("hello.txt"))
        {
            fileWriter.write("Hello everyone !");
            fileWriter.write("\nmarks : ");

            fileWriter.close();
        }
        catch(IOException e)
        {
            System.out.println(e.getMessage());
        }

        try(FileReader fileReader = new FileReader("hello.txt"))
        {
            char character;
            
            
        }
    }
}

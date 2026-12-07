package FileHandling;
// to import any regarding files use ".io" input output
// to work with IOException , import java.io.IOException
import java.io.*; // not imported automatically like java.lang
public class Main {
    
    // A stream is a sequence or flow of data between a program and a source or destination. 
        // An input stream reads data into the program, while an output stream sends data out of the program.
        // input : read, output : write

        // TWO STREAMS : BYTE STREAMS & CHARACTER STREAMS 

        // 1. BYTE STREAMS : FOR BIANRY DATA LIKE AUDIO, IMAGES, VIDEOS, PDF, SERIALIZED OBJECT
        // MAIN PARENT CLASS : InputStream & OutputStream  ,,,, COMMON FILE CLASSES : FileInputStream & FileOutputStream

        // 2. CHARACTER STREAMS : used for text data , source-code files and human readable text 
        // Main parent class : Reader & Writer ,,,, Common file classes : FileReader & FileWriter
        
    public static void main(String[] args) {

        // File handling is the process of creating, reading, writing, and updating files using a program.
        
        // How to write a file using java :

        // 1. FileWriter : good for small or medium-sized text files
        // 2. BufferedWriter : best performance for large amount of text
        // 3. PrintWriter : Best for structured data like reports and logs
        // 4. FileOutputStream : Best for binary files like audio and image files

        // FileWriter fileWriter = new FileWriter("example1.txt"); 
        // it's not safe to use it directly like this , cus it gives IOException i.e FileNotFound

        // "example.txt" is file name OR there can be an absolute path
        try(FileWriter fileWriter1 = new FileWriter("example.txt")){
            fileWriter1.write("I lovee pizzaa");
            System.out.println("File has been written");
        }
        // it's good to handle specfic type of exception NOT all Exceptions at once by "Exception"
        catch(IOException e){
            System.out.println("Could not write file.");
        }


        
        
    }
}

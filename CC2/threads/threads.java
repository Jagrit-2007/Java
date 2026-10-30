package CC2.threads;

public class threads {
    public static void main(String[] args) {
        
        Thread t1 = new Thread(() -> {

            try{
                for(int i = 1; i <= 5; i++)
                {
                    System.out.println("Thread 1 is working: " + 1);
                    Thread.sleep(2000);
                }
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    );
    }
}

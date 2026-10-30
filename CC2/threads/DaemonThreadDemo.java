package CC2.threads;

public class DaemonThreadDemo {
    public static void main(String[] args) {
        // 1. Create User Thread (Prints 1 to 5)
        Thread userThread = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("[User Thread] Number: " + i);
                
                // Complete/stop early after printing 5 numbers
                if (i == 5) {
                    System.out.println("--> [User Thread] Completed its work and exiting!");
                    break;
                }

                try {
                    Thread.sleep(1000); // 1-second delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "User-Thread");

        // 2. Create Daemon Thread (Attempts to print 1 to 10)
        Thread daemonThread = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("  [Daemon Thread] Number: " + i);
                try {
                    Thread.sleep(1000); // 1-second delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            // This statement will NOT be reached because the JVM terminates this thread early
            System.out.println("  [Daemon Thread] Finished all 10 numbers.");
        }, "Daemon-Thread");

        // Set the second thread as Daemon BEFORE starting it
        daemonThread.setDaemon(true);

        System.out.println("Starting both threads...");
        userThread.start();
        daemonThread.start();
        
        // Main thread finishes here, leaving userThread running
    }
}
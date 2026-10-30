package CC2.threads;

public class ThreadStateDemo {
    public static void main(String[] args) throws InterruptedException {
        // 1. Thread creation (NEW State)
        Thread workerThread = new Thread(() -> {
            try {
                // Work simulate karne ke liye 1.5 second sleep (TIMED_WAITING)
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted!");
            }
        });

        // 1. Object create hone par state
        System.out.println("1. Before start(): " + workerThread.getState()); // NEW

        // 2. Thread start karna
        workerThread.start();
        System.out.println("2. Right after start(): " + workerThread.getState()); // RUNNABLE

        // 3. Loop chala kar state monitor karna jab tak thread terminate na ho jaye
        while (workerThread.getState() != Thread.State.TERMINATED) {
            System.out.println("3. Inside Loop (Current State): " + workerThread.getState());
            
            // Main thread ko thoda pause de rahe hain taaki console spam na ho
            Thread.sleep(400); 
        }

        // 4. Thread khatam hone ke baad final state
        System.out.println("4. After completion: " + workerThread.getState()); // TERMINATED
    }
}


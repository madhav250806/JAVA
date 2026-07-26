
public class simpleThread extends Thread {
    // run() method contains the code that runs in the thread
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.err.println("Thread running: " + i);
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }

    public static void main(String[] args) {
        // Create an instance of the thread
        simpleThread thread = new simpleThread();

        // Start the thread
        thread.start();

        // Main thread work
        for (int i = 1; i <= 5; i++) {
            System.out.println("Main method: " + i);
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted");
            }
        }
    }
}

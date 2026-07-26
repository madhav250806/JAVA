public class Main {
    static class isalive_join extends Thread {
        public void run() {
            System.out.println("Child thread started");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {}
            System.out.println("Child thread finished");
        }
    }

    public static void main(String[] args) {
        isalive_join childThread = new isalive_join();
        childThread.start();

        while (childThread.isAlive()) {
            System.out.println("Main thread: Child thread is still alive.");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {}
        }

        try {
            childThread.join();
            System.out.println("Child thread join");
        } catch (InterruptedException e) {}

        System.out.println("Main thread: Child thread has finished.");
    }
}

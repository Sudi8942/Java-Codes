public class testp1 {

    public static void main(String[] args) {
        Object lock = new Object();
        Thread p = new Thread(new Printer(lock));
        Thread w = new Thread(new Writer(lock));

        p.start();
        w.start();
    }
}

class Printer implements Runnable {
    private final Object lock;
    private boolean isRunning = false;

    public Printer(Object lock) {
        this.lock = lock;
    }
    
    public void run() {
        synchronized (lock) {
            while (!isRunning) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Printing message...");
            isRunning = false;
            lock.notify();
        }
    }
}

class Writer implements Runnable {
    private final Object lock;

    public Writer(Object lock) {
        this.lock = lock;
    }

    @Override
    public void run() {
        synchronized (lock) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            boolean isRunning = true;
            System.out.println("Writing message");
            lock.notify();
        }
    }
}

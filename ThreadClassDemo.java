class AscendingThread extends Thread {
    public AscendingThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName() + ": " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

class DescendingThread extends Thread {
    public DescendingThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(getName() + ": " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class ThreadClassDemo {
    public static void main(String[] args) {
        AscendingThread t1 = new AscendingThread("Thread-Asc (1-10)");
        DescendingThread t2 = new DescendingThread("Thread-Desc (10-1)");

        t1.start();
        t2.start();
    }
}

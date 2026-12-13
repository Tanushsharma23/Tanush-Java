class NumberPrinter extends Thread {
    public NumberPrinter(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " -> " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class ThreadJoinDemo {
    public static void main(String[] args) throws InterruptedException {
        NumberPrinter thread1 = new NumberPrinter("Thread1");
        NumberPrinter thread2 = new NumberPrinter("Thread2");
        NumberPrinter thread3 = new NumberPrinter("Thread3");

        thread1.start();
        thread1.join();

        thread2.start();
        thread2.join(); 
        thread3.start();
        thread3.join(); 
        System.out.println("All threads have completed execution.");
    }
}

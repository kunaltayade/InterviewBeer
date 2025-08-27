public class PrintAbc {
    public static final Object Lock1 = new Object();
    public static int turn = 0; // 0 = A, 1 = B, 2 = C
    public static final int COUNT = 10;

    public static void main(String args[]) {
        ThreadDemo1 T1 = new ThreadDemo1();
        ThreadDemo2 T2 = new ThreadDemo2();
        ThreadDemo3 T3 = new ThreadDemo3(); // FIX: Use ThreadDemo3 instead of repeating ThreadDemo2

        T1.start();
        T2.start();
        T3.start();
    }

    private static class ThreadDemo1 extends Thread {
        public void run() {
            for (int i = 0; i < COUNT; i++) {
                synchronized (Lock1) {
                    while (turn % 3 != 0) {
                        try { Lock1.wait(); } catch (InterruptedException e) {}
                    }
                    System.out.print("A");
                    turn++;
                    Lock1.notifyAll();
                }
            }
        }
    }

    private static class ThreadDemo2 extends Thread {
        public void run() {
            for (int i = 0; i < COUNT; i++) {
                synchronized (Lock1) {
                    while (turn % 3 != 1) {
                        try { Lock1.wait(); } catch (InterruptedException e) {}
                    }
                    System.out.print("B");
                    turn++;
                    Lock1.notifyAll();
                }
            }
        }
    }

    private static class ThreadDemo3 extends Thread {
        public void run() {
            for (int i = 0; i < COUNT; i++) {
                synchronized (Lock1) {
                    while (turn % 3 != 2) {
                        try { Lock1.wait(); } catch (InterruptedException e) {}
                    }
                    System.out.print("C");
                    turn++;
                    Lock1.notifyAll();
                }
            }
        }
    }
}

class PrintABC {
    private int turn = 0;
    private final int limit = 10;

    public void printA() throws InterruptedException {
        for (int i = 0; i < limit; i++) {
            synchronized (this) {
                while (turn % 3 != 0) wait();
                System.out.print("A");
                turn++;
                notifyAll();
            }
        }
    }

    public void printB() throws InterruptedException {
        for (int i = 0; i < limit; i++) {
            synchronized (this) {
                while (turn % 3 != 1) wait();
                System.out.print("B");
                turn++;
                notifyAll();
            }
        }
    }

    public void printC() throws InterruptedException {
        for (int i = 0; i < limit; i++) {
            synchronized (this) {
                while (turn % 3 != 2) wait();
                System.out.print("C");
                turn++;
                notifyAll();
            }
        }
    }

    public static void main(String[] args) {
        PrintABC obj = new PrintABC();
        new Thread(() -> {
            try { obj.printA(); } catch (InterruptedException e) {}
        }).start();
        new Thread(() -> {
            try { obj.printB(); } catch (InterruptedException e) {}
        }).start();
        new Thread(() -> {
            try { obj.printC(); } catch (InterruptedException e) {}
        }).start();
    }
}

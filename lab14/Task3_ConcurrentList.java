package lab14;

import java.util.concurrent.CopyOnWriteArrayList;

class ListWorker extends Thread {
    CopyOnWriteArrayList<Integer> list;

    ListWorker(CopyOnWriteArrayList<Integer> list) {
        this.list = list;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            list.add(i);
            System.out.println(Thread.currentThread().getName() + " added " + i);
        }
    }
}

public class Task3_ConcurrentList {
    public static void main(String[] args) {
        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();

        Thread t1 = new ListWorker(list);
        Thread t2 = new ListWorker(list);
        Thread t3 = new ListWorker(list);

        t1.start();
        t2.start();
        t3.start();
    }
}

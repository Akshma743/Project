class SharedQueue {

    private int data;
    private boolean available = false;

    public synchronized void produce(int value) throws InterruptedException {

        while (available) {
            wait();
        }

        data = value;
        available = true;

        System.out.println("Produced : " + data);

        notify();
    }

    public synchronized void consume() throws InterruptedException {

        while (!available) {
            wait();
        }

        System.out.println("Consumed : " + data);

        available = false;

        notify();
    }
}

class Producer extends Thread {

    SharedQueue queue;

    Producer(SharedQueue q) {
        queue = q;
    }

    public void run() {

        try {

            for (int i = 1; i <= 5; i++) {
                queue.produce(i);
                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class Consumer extends Thread {

    SharedQueue queue;

    Consumer(SharedQueue q) {
        queue = q;
    }

    public void run() {

        try {

            for (int i = 1; i <= 5; i++) {
                queue.consume();
                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class ProducerConsumerDemo {

    public static void main(String[] args) {

        SharedQueue queue = new SharedQueue();

        Producer p = new Producer(queue);
        Consumer c = new Consumer(queue);

        p.start();
        c.start();
    }
}
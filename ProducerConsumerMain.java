import java.util.concurrent.Semaphore;
class Buffer {
    private final int[] items;
    private int in = 0, out = 0, size = 0;
    private final Semaphore mutex = new Semaphore(1); 
    private final Semaphore empty;  
    private final Semaphore full;   
    public Buffer(int capacity) {
        items = new int[capacity];
        empty = new Semaphore(capacity); 
        full = new Semaphore(0);         
    }
    public void produce(int item) throws InterruptedException {
        empty.acquire();   
        mutex.acquire();   
        items[in] = item;
        in = (in + 1) % items.length;
        size++;
        System.out.println("Produced: " + item);
        mutex.release();   
        full.release();    
    }
    public int consume() throws InterruptedException {
        full.acquire();    
        mutex.acquire();   
        int item = items[out];
        out = (out + 1) % items.length;
        size--;
        System.out.println("Consumed: " + item);
        mutex.release();   
        empty.release();  
        return item;
    }
}
class Producer implements Runnable {
    private final Buffer buffer;
    public Producer(Buffer buffer) {
        this.buffer = buffer;
    }
    @Override
    public void run() {
        try {
            int item = 1;
            while (true) {
                buffer.produce(item++);
                Thread.sleep(500); 
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
class Consumer implements Runnable {
    private final Buffer buffer;
    public Consumer(Buffer buffer) {
        this.buffer = buffer;
    }
    @Override
    public void run() {
        try {
            while (true) {
                buffer.consume();
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
public class ProducerConsumerMain {
    public static void main(String[] args) {
        Buffer buffer = new Buffer(5); 
        Thread producer = new Thread(new Producer(buffer));
        Thread consumer = new Thread(new Consumer(buffer));
        producer.start();
        consumer.start();
    }
}
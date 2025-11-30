import java.util.concurrent.Semaphore;
class ReadWriteLock {
    private int readers = 0;                     
    private final Semaphore mutex = new Semaphore(1);  
    private final Semaphore wrt = new Semaphore(1); 
    public void startRead() throws InterruptedException {
        mutex.acquire();
        readers++;
        if (readers == 1) {  
            wrt.acquire();
        }
        mutex.release();
    }
    public void endRead() throws InterruptedException {
        mutex.acquire();
        readers--;
        if (readers == 0) {
            wrt.release();
        }
        mutex.release();
    }
    public void startWrite() throws InterruptedException {
        wrt.acquire();
    }
    public void endWrite() {
        wrt.release();
    }
}
class Reader implements Runnable {
    private final ReadWriteLock rwLock;
    private final int id;
    Reader(ReadWriteLock rwLock, int id) {
        this.rwLock = rwLock;
        this.id = id;
    }
    @Override
    public void run() {
        try {
            while (true) {
                rwLock.startRead();
                System.out.println("Reader " + id + " is reading");
                Thread.sleep(500); 
                rwLock.endRead();
                Thread.sleep(500);  
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
class Writer implements Runnable {
    private final ReadWriteLock rwLock;
    private final int id;
    Writer(ReadWriteLock rwLock, int id) {
        this.rwLock = rwLock;
        this.id = id;
    }
    @Override
    public void run() {
        try {
            while (true) {
                rwLock.startWrite();
                System.out.println("Writer " + id + " is writing");
                Thread.sleep(1000);  
                rwLock.endWrite();
                Thread.sleep(1000);  
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
public class ReaderWriterMain {
    public static void main(String[] args) {
        ReadWriteLock rwLock = new ReadWriteLock();
        for (int i = 1; i <= 3; i++) {
            new Thread(new Reader(rwLock, i)).start();
        }
        for (int i = 1; i <= 2; i++) {
            new Thread(new Writer(rwLock, i)).start();
        }
    }
}
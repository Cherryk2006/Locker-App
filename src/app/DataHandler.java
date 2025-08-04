package app;

import java.util.concurrent.locks.ReentrantLock;

public class DataHandler {

    private final ReentrantLock lock = new ReentrantLock();

    public int modify(int num) {
        lock.lock(); // блокуємо доступ
        try {
            num = num * 3;
            return num;
        } finally {
            lock.unlock();
        }
    }
}

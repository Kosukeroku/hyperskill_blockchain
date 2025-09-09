import java.util.concurrent.atomic.AtomicInteger;

class RequestCounter {
    AtomicInteger counter = new AtomicInteger();

    public void increment() {
        counter.incrementAndGet();
    }

    public int getCount() {
        return counter.get();
    }
}
class ThreadUtil {
    static Thread createThreadInNewState() {
        Runnable runnable = () -> {
            System.out.println("Thread created");
        };

        return new Thread(runnable);
    }
}

class Main {
    public static void main(String[] args) {
        Thread thread = ThreadUtil.createThreadInNewState();
        System.out.println(thread.getState());
    }
}
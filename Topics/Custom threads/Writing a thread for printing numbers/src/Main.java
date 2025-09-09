class NumbersThread extends Thread {

    private int lower, upper;

    public NumbersThread(int from, int to) {
        // implement the constructor
        lower = from;
        upper = to;
    }

    public void run() {
        for (int i = lower; i <= upper; i++) {
            System.out.println(i);
        }
    }
}
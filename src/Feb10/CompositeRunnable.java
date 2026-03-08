package Feb10;

import Feb27.Main;

public class CompositeRunnable implements Runnable{
    private int start, end;
    public static ThreadSafeCounter count = new ThreadSafeCounter();

    public CompositeRunnable(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }
        int cntloc = 0;
        for (int i = start; i <= end; i++) {
            for (int j = 2; j<i; j++) {
                if (i%j == 0) {
                    count.increment();
                    cntloc++;
                    break;
                }
            }
        }
//        Main.maincount += cntloc;
//        System.out.println(end + " COUNT = " + count);
//        System.out.println("MAINCOUNT = " + Main.maincount);
    }
}

import java.util.concurrent.BlockingQueue;

public class ThreadPoolRunnable implements Runnable {

    private Thread thread = null;
    private BlockingQueue taskQueue = null;
    private boolean isStopped = false;

    public ThreadPoolRunnable(BlockingQueue taskQueue) {
        this.taskQueue = taskQueue;
    }
    @Override
    public void run() {
     this.thread = Thread.currentThread();
     while (!isStopped) {
         try {
             Runnable runnable = (Runnable) taskQueue.take();
             runnable.run();
         }catch (InterruptedException e){
           /*Log or Report an exception
             but keep thread pool alive*/
         }
     }
    }

    public synchronized void doStop(){
        isStopped = true;
        this.thread.interrupt();
    }

    public synchronized boolean isStopped() {
        return isStopped;
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ThreadPool {
  private BlockingQueue<Runnable> queue;
  private List<ThreadPoolRunnable> runnables = new ArrayList<>();
  private boolean isStopped = false;

    public ThreadPool(int noOfThreads, int maxNoOfTasks) {
        queue = new ArrayBlockingQueue(maxNoOfTasks);
        for (int i = 0; i < noOfThreads; i++) {
            ThreadPoolRunnable threadPoolRunnable = new ThreadPoolRunnable(queue);
            runnables.add(threadPoolRunnable);
        }
        for (ThreadPoolRunnable threadPoolRunnable : runnables) {
            new Thread(threadPoolRunnable).start();
        }
    }
    public synchronized void execute(Runnable task) throws Exception{
        if (this.isStopped) throw new Exception("ThreadPool is stopped");
        this.queue.offer(task);
    }
    public synchronized void stop(){
        this.isStopped = true;
        for (ThreadPoolRunnable runnable : runnables) {
            runnable.doStop();
        }
    }

    public synchronized void waitUntilAllTasksFinished() {
        while (this.queue.size() > 0) {
            try {
                Thread.sleep(100);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}

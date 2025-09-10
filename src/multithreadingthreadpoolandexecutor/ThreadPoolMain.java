package multithreadingthreadpoolandexecutor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolMain {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);  //recycle threads

        Runnable processor1 = new MessageProcessor(2);
        executor.execute(processor1);

        Runnable processor2 = new MessageProcessor(3);
        executor.execute(processor2);

        Runnable processor3 = new MessageProcessor(4);
        executor.execute(processor3);
        executor.shutdown();  //Rejects any new Tasks from being submitted. Gracefully terminates all previously submitted tasks.
//        executor.shutdownNow(); //Attempts to stop all actively executing tasks, halts the processing of waiting tasks, and returns a list of the tasks that were awaiting execution.

        System.out.println("Submitted all tasks");

    }

}

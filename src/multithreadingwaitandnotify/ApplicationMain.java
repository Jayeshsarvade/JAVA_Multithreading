package multithreadingwaitandnotify;

import java.util.ArrayList;
import java.util.List;

public class ApplicationMain {

    public static void main(String[] args) {

        List<Integer> questionList = new ArrayList<Integer>();
        Producer producer = new Producer(questionList);
        Consumer consumer = new Consumer(questionList);
        Thread t1 = new Thread(producer);
        Thread t2 = new Thread(consumer);

        t1.start();
        t2.start();

    }
}

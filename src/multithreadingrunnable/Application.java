package multithreadingrunnable;

public class Application {
    public static void main(String[] args) {
        System.out.println("Starting thread 1...");
        Thread t1 = new Thread(new Task("Thread-a"));
        t1.start();
//        taskRunner.start();   // We cannot start again previous thread if you want to run it again, create a new object and start()
        System.out.println("Starting thread 2...");
        Thread t2 = new Thread(new Task("Thread-b"));
        t2.start();
    }
}

class Task implements Runnable{

    String name;

    public Task(String name){
        this.name = name;
    }
    public void run(){
        Thread.currentThread().setName(this.name);
        try {

            for (int i = 0; i<=10; i++){
                System.out.println("number: "+i+" - "+ Thread.currentThread().getName());
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

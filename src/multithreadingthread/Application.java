package multithreadingthread;

public class Application {
    public static void main(String[] args) {
        System.out.println("Starting thread 1...");
        Task taskRunner = new Task("Thread-a");
        taskRunner.start();
//        taskRunner.start();   // We cannot start again previous thread if you want to run it again, create a new object and start()
        System.out.println("Starting thread 2...");
        Task taskRunner2 = new Task("Thread-b");
        taskRunner2.start();
    }
}

class Task extends Thread{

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

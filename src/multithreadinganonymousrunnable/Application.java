package multithreadinganonymousrunnable;

public class Application {
    public static void main(String[] args) {
        System.out.println("Starting thread 1...");
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {

                    for (int i = 0; i<=10; i++){
                        System.out.println("number: "+i+" - "+ Thread.currentThread().getName());
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        t1.start();
//        taskRunner.start();   // We cannot start again previous thread if you want to run it again, create a new object and start()
        System.out.println("Starting thread 2...");
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {

                    for (int i = 0; i<=10; i++){
                        System.out.println("number: "+i+" - "+ Thread.currentThread().getName());
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        t2.start();
    }
}


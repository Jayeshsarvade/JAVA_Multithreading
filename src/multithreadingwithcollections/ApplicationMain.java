package multithreadingwithcollections;

public class ApplicationMain {
    public static void main(String[] args) throws InterruptedException {

        InventoryManager inventoryManager = new InventoryManager();
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    inventoryManager.populateSoldProduct();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                inventoryManager.displaySoldProducts();
            }
        });
        t1.start();
        Thread.sleep(2000);
        t2.start();
    }
}

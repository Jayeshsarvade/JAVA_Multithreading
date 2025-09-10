package multithreadingwithcollections;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class InventoryManager {

    List<Product> soldProductList = new CopyOnWriteArrayList<>();
    List<Product> purchasedProductList = new CopyOnWriteArrayList<>();

    public void populateSoldProduct() throws InterruptedException {
        for (int i = 0; i<=100; i++){
            Product product = new Product(i, " test_product "+i);
            soldProductList.add(product);
            System.out.println("Added:"+ product);
            Thread.sleep(100);
        }
    }

    public void displaySoldProducts(){
        for (Product prod: soldProductList){
            System.out.println("Printing Sold Product: "+ prod);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

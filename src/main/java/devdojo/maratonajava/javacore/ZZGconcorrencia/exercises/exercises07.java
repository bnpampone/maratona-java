package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class exercises07 {
    public static void main(String[] args) {

        ReentrantReadWriteLock rrw = new ReentrantReadWriteLock();

        Product products = new Product(rrw);

        products.addProduct("Notebook", 10);
        products.addProduct("Mouse", 20);

        Runnable readerTask = () -> {
          products.getAllProducts();
        };

        Runnable writerTask = () -> {
          products.addProduct("Teclado", 15);
        };

        Thread reader1 = new Thread(readerTask);
        Thread reader2 = new Thread(readerTask);
        Thread reader3 = new Thread(readerTask);

        Thread writer1 = new Thread(writerTask);
        Thread writer2 = new Thread(writerTask);

        reader1.start();
        reader2.start();
        reader3.start();
        writer1.start();
        writer2.start();
    }

    public static class Product {
        private final Map<String, Integer> products = new HashMap<>();

        private final ReentrantReadWriteLock rrw;


        public Product(ReentrantReadWriteLock rrw) {
            this.rrw = rrw;
        }

        public void addProduct(String name, int quantity){
            rrw.writeLock().lock();

            try{
                Thread.sleep(1000);
                products.put(name, quantity);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                rrw.writeLock().unlock();
            }
        }

        public void getAllProducts(){
            rrw.readLock().lock();
            try {
                Thread.sleep(1000);

                for (Map.Entry<String, Integer> entry : products.entrySet()) {
                    System.out.println(entry.getKey() + " - " + entry.getValue());
                }

            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                rrw.readLock().unlock();
            }
        }
    }

}

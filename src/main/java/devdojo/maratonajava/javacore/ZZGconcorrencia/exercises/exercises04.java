package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.concurrent.locks.ReentrantLock;

public class exercises04 {
    public static void main(String[] args) {
        Resource task = new Resource();

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();
    }
    public static class Resource implements Runnable{
        private final ReentrantLock lock = new ReentrantLock();
        @Override
        public void run() {
            accessResource();
        }

        public void accessResource(){
            if (lock.tryLock()) {
                try {
                    System.out.println(Thread.currentThread().getName() + " acessou o recurso");
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    System.out.println(Thread.currentThread().getName() + " liberou o recurso");
                    lock.unlock();
                }
            } else {
                System.out.println(Thread.currentThread() + " lock ocupado...");
            }
        }
    }
}

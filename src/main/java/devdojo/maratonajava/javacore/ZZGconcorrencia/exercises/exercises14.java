package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class exercises14 {
    public static void main(String[] args) {
        ThreadFactory factory = new Factory();
        Task task = new Task();
        ExecutorService executorService = Executors.newFixedThreadPool(3, factory);

        for (int i = 0; i < 5; i++) {
            executorService.submit(task);
        }

        executorService.shutdown();
        try {
            executorService.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    public static class Factory implements ThreadFactory {
        int counter = 1;
        @Override
        public Thread newThread(Runnable task) {
            Thread thread = new Thread(task, "MeuPool-Thread-" + counter++);
            thread.setDaemon(false);
            return thread;
        }
    }

    public static class Task implements Runnable{
        @Override
        public void run() {
            System.out.println("Working hard to joing to ifood..." +
                    " ====== " + Thread.currentThread().getName() + " - " + Thread.currentThread().isDaemon());
        }
    }
}

package academy.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class exercises11 {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 15; i++) {
            executorService.execute(new Task((i)));
        }

        executorService.shutdown();
        try {
            executorService.awaitTermination(35, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All taks were completed");
    }

    public static class Task implements Runnable {
        private final int id;

        public Task(int id) {
            this.id = id;
        }

        @Override
        public void run() {
                System.out.println(Thread.currentThread().getName() + " performing task " + id);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
    }
}

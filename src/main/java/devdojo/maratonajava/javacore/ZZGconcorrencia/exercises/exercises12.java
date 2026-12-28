package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.concurrent.*;

public class exercises12 {
    public static void main(String[] args) {
        ScheduledExecutorService scheduled = Executors.newScheduledThreadPool(1);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        CountDownLatch latch = new CountDownLatch(1);

        Task task = new Task();

        System.out.println("Monitoramento iniciado");

//        scheduled.schedule(task, 3, TimeUnit.SECONDS);
        ScheduledFuture<?> scheduledFuture = scheduled.scheduleAtFixedRate(task, 2, 3, TimeUnit.SECONDS);

        scheduled.schedule(() -> {
            System.out.println("Cancelando Monitoramento");
            scheduledFuture.cancel(false);
            scheduled.shutdown();

            latch.countDown();
        }, 15, TimeUnit.SECONDS);

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Callable<Integer> callable = () -> ThreadLocalRandom.current().nextInt(1, 101);
        Future<Integer> future = executor.submit(callable);
        try {
            Integer number = future.get(2, TimeUnit.SECONDS);
            System.out.println("Numero sorteado: " + number);
            executor.shutdown();
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            e.printStackTrace();
        }
    }
    public static class Task implements Runnable {
        @Override
        public void run() {
        System.out.println("Tarefa em monitoramento.");
        }
    }


}

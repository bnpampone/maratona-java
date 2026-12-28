package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.concurrent.*;

public class exercises05 {
    public static class Task implements Runnable {
        private final BlockingQueue<Integer> queue;

        public Task(BlockingQueue<Integer> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                int element = 0;
                try {
                    element = queue.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Consumer " + Thread.currentThread().getName() + " have consumed the " + element + " from queue");
            }
        }
    }
        public static void main(String[] args) {
            BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
            Thread producer = new Thread(() -> {
                for (int i = 0; i < 10; i++) {
                    try {
                        System.out.println("Producer have add " + i + " to the queue - " + Thread.currentThread().getName());
                        queue.put(i);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            });

            Task task = new Task(queue);

            Thread consumer1 = new Thread(task);
            Thread consumer2 = new Thread(task);

            producer.start();
            consumer1.start();
            consumer2.start();

        }
}

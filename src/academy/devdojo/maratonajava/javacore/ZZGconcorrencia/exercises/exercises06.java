package academy.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.LinkedList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class exercises06 {
    public static class Task implements Runnable {
        private final LinkedList<Integer> queue;

        public Task(LinkedList<Integer> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            synchronized (queue) {
                for (int i = 0; i < 5; i++) {

                while (queue.isEmpty()){
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                        int element = 0;
                        element = queue.remove();
                        System.out.println("Consumer " + Thread.currentThread().getName() + " have consumed the " + element + " from queue");

                        queue.notifyAll();
                }
            }
        }
    }
        public static void main(String[] args) {
            LinkedList<Integer> queue = new LinkedList<>();
            Thread producer = new Thread(() -> {
                synchronized (queue) {
                    for (int i = 0; i < 10; i++) {

                    while (queue.size() == 5) {
                        try {
                            queue.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }

                            System.out.println("Producer have add " + i + " to the queue - " + Thread.currentThread().getName());
                            queue.add(i);
                            queue.notifyAll();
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

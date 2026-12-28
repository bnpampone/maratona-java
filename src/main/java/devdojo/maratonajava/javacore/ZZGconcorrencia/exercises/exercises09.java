package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.concurrent.ArrayBlockingQueue;

public class exercises09 {
    public static void main(String[] args) {
        ArrayBlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);
        Produce produce = new Produce(queue);
        Consume consume1 = new Consume(queue, 3);
        Consume consume2 = new Consume(queue, 3);
        Consume consume3 = new Consume(queue, 4);

        Thread producer = new Thread(produce);
        Thread consumer1 = new Thread(consume1, "Consumer 1");
        Thread consumer2 = new Thread(consume2, "Consumer 2");
        Thread consumer3 = new Thread(consume3, "Consumer 3");

        producer.start();
        consumer1.start();
        consumer2.start();
        consumer3.start();
    }

    public static class Produce implements Runnable {
        private final ArrayBlockingQueue<Integer> queue;

        public Produce(ArrayBlockingQueue<Integer> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            for (int i = 0; i < 10; i++) {
                try {
                    System.out.println(Thread.currentThread().getName() + "have added the element " + i);
                    queue.put(i);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static class Consume implements Runnable {
        private final ArrayBlockingQueue<Integer> queue;
        int amaount;

        public Consume(ArrayBlockingQueue<Integer> queue, int amaount) {
            this.queue = queue;
            this.amaount = amaount;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i < amaount; i++) {
                    int element = queue.take();
                    System.out.println(Thread.currentThread().getName() + " consuming the element " + element);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

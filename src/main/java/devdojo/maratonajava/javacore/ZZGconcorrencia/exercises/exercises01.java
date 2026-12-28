package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

public class exercises01 {
    public static void main(String[] args) {
        Task task1= new Task(1);
        Task task2= new Task(2);
        Task task3= new Task(3);

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);
        Thread t3 = new Thread(task3);

        t1.start();
        t2.start();
        t3.start();
    }

    public static class Task implements  Runnable{
        int number;

        public Task(int number) {
            this.number = number;
        }

        public int getNumber() {
            return number;
        }

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName() + " executando tarefa " + getNumber());

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("Thread " + Thread.currentThread().getName() + " finalizou!");
        }
    }
}

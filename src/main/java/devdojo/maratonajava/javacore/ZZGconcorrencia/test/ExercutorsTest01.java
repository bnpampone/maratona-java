package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class Printer implements Runnable {
    private final int num;

    Printer(int num) {
        this.num = num;
    }

    @Override
    public void run() {
        System.out.printf("%s iniciou: %d%n", Thread.currentThread().getName(), num);
        try {
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.printf("%s finalizou%n", Thread.currentThread().getName());
    }
}

public class ExercutorsTest01 {
    public static void main(String[] args) {
//        System.out.println(Runtime.getRuntime().availableProcessors()); // Quantidade de Threads disponivel na maquina
//        ExecutorService executorService = Executors.newFixedThreadPool(4); // Tamanho fixo de Threads, no qual é passado em seu construtor
//        ExecutorService executorService = Executors.newSingleThreadExecutor(); // Apenas permite a criação de uma unica thread
        ExecutorService executorService = Executors.newCachedThreadPool(); // Cria Threads conforme necessario, e reutiliza conforme tarefas pedentes, e apos 60s apaga as que nao utiliza
        executorService.execute(new Printer(1));
        executorService.execute(new Printer(2));
        executorService.execute(new Printer(3));
        executorService.execute(new Printer(4));
        executorService.execute(new Printer(5));
        executorService.execute(new Printer(6));
        executorService.shutdown();
        System.out.println("Progama foi finalizado");
    }
}

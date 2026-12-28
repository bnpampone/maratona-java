package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class exercises08 {
    public static void main(String[] args) {
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();

        list.add("Estudar Java");
        list.add("Estudar Threads");
        list.add("Estudar CompleatbleFuture");
        list.add("Estudar SQL");
        list.add("Estudar Spring");

        Iterator<String> iterator = list.iterator();

        Thread read = new Thread(() -> {
            while (iterator.hasNext()) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println(iterator.next());
            }
        });

        Thread newTasks = new Thread(() -> {
            System.out.println("Nova tarefa adicionada: Estudar Docker"); list.add("Estudar Docker");
            System.out.println("Nova tarefa adicionada: Estudar Kubernetes"); list.add("Estudar Kubernetes");
            System.out.println("Nova tarefa adicionada: Estudar AWS"); list.add("Estudar AWS");
        });

        Thread removeTasks = new Thread(() -> {
            list.remove("Estudar Java");
            list.remove("Estudar SQL");
        });

        read.start();
        newTasks.start();
        removeTasks.start();

        try {
            read.join();
            newTasks.join();
            removeTasks.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Lista Final: " + list);
    }
}

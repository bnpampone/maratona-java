package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class exercises16 {
    public static void main(String[] args) {

        List<Integer> list = List.of(1, 2, 3, 4, 5);
        List<CompletableFuture<String>> completableFutures = list.stream()
                .map(id -> CompletableFuture.supplyAsync(() -> executeTask(id)))
                .collect(Collectors.toList());

        CompletableFuture<Object> anyOf = CompletableFuture.anyOf(completableFutures.toArray(CompletableFuture[]::new));
        CompletableFuture<Void> allOf = CompletableFuture.allOf(completableFutures.toArray(CompletableFuture[]::new));

        String first = (String) anyOf.join();
        allOf.join();

        System.out.println("========= Any Of =========");
        System.out.println("First task completed: " + first);
        System.out.println("Future completed? " + anyOf.isDone());

        System.out.println("========= All Of =========");
        completableFutures.forEach(future -> System.out.println(future.join()));

    }

    private static String executeTask(int id) {
        int timer = ThreadLocalRandom.current().nextInt(1, 6);

        try {
            Thread.sleep(timer * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

        String result = "Task " + id + " finalizada!";
        System.out.println(result);

        return result;
    }
}

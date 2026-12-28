package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.test;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadTest01 {
    private static final ScheduledExecutorService exercutor = Executors.newScheduledThreadPool(1);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static void beeper(){
        Runnable r = () -> {
            System.out.println(LocalTime.now().format(formatter) + " beep");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

//        exercutor.schedule(r, 5, TimeUnit.SECONDS); // Realiza a operação apenas uma unica vez, por exemplo, como se fosse um despertador criado para desparar apenas uma vez
//        ScheduledFuture<?> scheduleWithFixedDelay = exercutor.scheduleWithFixedDelay(r, 1, 5, TimeUnit.SECONDS); // Conta os tempos do sleep e do fixed separadamente, ou seja em 5s sleep e 5s delay, o tempo total é 10s, pois passa os 5s do sleep e dps 5s do delay
        ScheduledFuture<?> scheduleWithFixedDelay = exercutor.scheduleAtFixedRate(r, 1, 5, TimeUnit.SECONDS); // Conta o tempo continuamente ou seja, 5s sleep e 5s de delay, é "0" pois ele já passou 5s esperando no delay. Tendo forma periodica padrão: 0, 5 , 10, 15...
        exercutor.schedule(() -> { // Operação que será executada apenas uma vez, pois é um "schedule"
            System.out.println("Cancelando o scheduleWithFixedDelay");
            scheduleWithFixedDelay.cancel(false); // Cancel -> Deve interromper a operação se ainda estiver rodando?? FALSE = NÃO, TRUE = SIM
            exercutor.shutdown(); // Assegura que nenhuma tarefa a mais será iniciada após o shutdown ser disparado
        }, 20, TimeUnit.SECONDS);
    }

    public static void main(String[] args) {
        System.out.println(LocalTime.now().format(formatter));
        beeper();
    }
}

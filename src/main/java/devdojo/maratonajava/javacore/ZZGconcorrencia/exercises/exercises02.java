package main.java.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class exercises02 {
    public static class Task implements Runnable{
        BankAccount account = new BankAccount();


        public Task(BankAccount account) {
            this.account = account;
        }

        @Override
        public void run() {
            account.deposit(100);
        }
    }
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        System.out.println("Saldo inicial: " + account.getBalance());
        for (int i = 0; i < 10; i++) {
            executorService.execute(new Task(account));
        }

        executorService.shutdown();

        try {
            executorService.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Total de depositos: " + account.getTotalDepositis());
        System.out.println("Saldo final: " + account.getBalance());


    }

    public static class BankAccount{
        private final AtomicInteger totalDepositis = new AtomicInteger();
        int balance = 1000;

        public BankAccount() {
        }

        public int getBalance() {
            return balance;
        }

        public synchronized void deposit(double amount){
            balance += amount;
            totalDepositis.incrementAndGet();
            System.out.println("deposit successfully carried out in the amount of " + amount);
        }

        public synchronized void withdraw(double amount){
            if(amount <= balance){
                System.out.println("withdraw made in the amount of " + amount + " dollars");
                balance -= amount;
            } else {
                System.out.println("insufficient balance to carry out the withdrawal of + " + amount + " dollars");
            }

        }

        public synchronized void consultBalance(){
            System.out.println("current balance of " + balance + " dollars");
        }

        public int getTotalDepositis() {
            return totalDepositis.get();
        }
    }
}

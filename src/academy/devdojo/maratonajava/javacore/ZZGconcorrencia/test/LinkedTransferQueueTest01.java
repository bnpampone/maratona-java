package academy.devdojo.maratonajava.javacore.ZZGconcorrencia.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Time;

import java.util.concurrent.*;

public class LinkedTransferQueueTest01 {
    public static void main(String[] args) throws InterruptedException {
//        ConcurrentLinkedDeque, SynchronousQueue, LinkedBlockingDeque
        TransferQueue<Object> tq = new LinkedTransferQueue<>();
        System.out.println(tq.add("Breno")); // If tq can add to queue return, else return IllegalStateException
        System.out.println(tq.offer("Breno")); // If tq can add to queue return true, if you don't have capacity on the queue, return false
        System.out.println(tq.offer("Breno", 10, TimeUnit.SECONDS)); // If he cant add, he tries to add, for 10 seconds
        tq.put("DevDojo");// If dont have capacity available, he takes the lock while any capacity available is open for him
        if (tq.hasWaitingConsumer()) {
            tq.transfer("DevDojo"); // Will block the Thread, waiting for an element be found that was insert at the ()
        }
        System.out.println(tq.tryTransfer("Academy")); // Will try transfer immediately, if he doesn't exist return false
        System.out.println(tq.tryTransfer("Academy", 5, TimeUnit.SECONDS)); // Will try transfer for 5 seconds, if he doesn't exist return false
        System.out.println(tq.element()); // Looks like peek, return the first element of the queue but doesn't remove him, if the queue were null, return Exception
        System.out.println(tq.peek()); // Return the first element but doesn't remove, and null if the queue were null
        System.out.println(tq.poll()); // Return the first element and remove, and null if the queue were null
        System.out.println(tq.remove()); // Return the first element and remove, and Exception if the queue were null
        System.out.println(tq.take()); // Return the first element and remove, and will be waiting (locked) if the queue were null
        System.out.println(tq.remainingCapacity()); // Return the capacity available on the queue
    }
}

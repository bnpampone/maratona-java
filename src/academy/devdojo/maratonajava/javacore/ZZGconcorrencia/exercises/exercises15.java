package academy.devdojo.maratonajava.javacore.ZZGconcorrencia.exercises;

import academy.devdojo.maratonajava.javacore.ZZGconcorrencia.dominio.Discount;
import academy.devdojo.maratonajava.javacore.ZZGconcorrencia.dominio.Quote;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class exercises15 {
    public static class Loja {
        private String nome;
        private int price;
        private Discounts discounts;

        public Loja(String nome, int price, Discounts discounts) {
            this.nome = nome;
            this.price = price;
            this.discounts = discounts;
        }

        public String getNome() {
            return nome;
        }

        public int getPrice() {
            return price;
        }

        public Discounts getDiscounts() {
            return discounts;
        }

        public static Loja newLoja(String value){
            String[] values = value.split(":");
            int price = Integer.parseInt(values[1]);

            return new Loja(values[0], price, Discounts.valueOf(values[2]));
        }

        public String applyDiscount(){
            double discountValue = (double) price * (100 - discounts.getValor()) / 100;
            return String.format("%s | original price: %d.00 | Applying discount code %s | Final price: %.2f", nome, price, discounts, discountValue);
        }
    }

    public static void main(String[] args) {
        List<String> stores = List.of("Store 1", "Store 2", "Store 3", "Store 4");
        Loja s1 = new Loja("Store 1", 1000, Discounts.BRONZE);
        Loja s2 = new Loja("Store 2", 500, Discounts.SILVER);
        Loja s3 = new Loja("Store 3", 1300, Discounts.NONE);
        Loja s4 = new Loja("Store 4", 750, Discounts.GOLD);

        List<Loja> lojas = List.of(s1, s2, s3, s4);

        List<CompletableFuture<String>> future = lojas.stream().map(s -> CompletableFuture.supplyAsync(() -> s.getNome() + ":" + s.getPrice() + ":" + s.getDiscounts()))
                .map(cf -> cf.thenApply(Loja::newLoja))
                .map(cf -> cf.thenCompose(loja -> CompletableFuture.supplyAsync(loja::applyDiscount))).collect(Collectors.toList());

        future.stream().map(CompletableFuture::join).forEach(System.out::println);
    }



    public enum Discounts{
        NONE(0),
                BRONZE(5),
                SILVER(10),
                GOLD(15);

        private final int valor;

        public int getValor() {
            return valor;
        }

        Discounts(int valor) {
            this.valor = valor;
        }
    }
}

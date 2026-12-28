package main.java.devdojo.maratonajava.javacore.Zgenerics.test;

import main.java.devdojo.maratonajava.javacore.Zgenerics.dominio.Barco;
import main.java.devdojo.maratonajava.javacore.Zgenerics.dominio.Carro;
import main.java.devdojo.maratonajava.javacore.Zgenerics.servico.RentalService;

import java.util.ArrayList;
import java.util.List;

public class ClasseGenericaTest03 {
    public static void main(String[] args) {
        List<Barco> barcosDisponiveis = new ArrayList<>(List.of(new Barco("Lancha"), new Barco("Canoa")));
        List<Carro> carrosDisponiveis = new ArrayList<>(List.of(new Carro("BMW"), new Carro("Mercedez-Benz")));

        RentalService<Carro> rentalServiceCarro = new RentalService<>(carrosDisponiveis);
        Carro carro = rentalServiceCarro.buscarObjetoDisponivel();
        System.out.println("usando carro por um mês...");
        rentalServiceCarro.retornarObjetoAlugado(carro);

        System.out.println("======================");
        RentalService<Barco> rentalServiceBarco = new RentalService<>(barcosDisponiveis);
        Barco barco = rentalServiceBarco.buscarObjetoDisponivel();
        System.out.println("usando carro por um mês...");
        rentalServiceBarco.retornarObjetoAlugado(barco);

    }
}

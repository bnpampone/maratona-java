package main.java.devdojo.maratonajava.javacore.Zgenerics.test;

import main.java.devdojo.maratonajava.javacore.Zgenerics.dominio.Barco;
import main.java.devdojo.maratonajava.javacore.Zgenerics.servico.BarcoRentavelService;

public class ClasseGenericaTest02 {
    public static void main(String[] args) {
        BarcoRentavelService barcoRentavelService = new BarcoRentavelService();
        Barco barco = barcoRentavelService.buscarBarcoDisponivel();
        System.out.println("usando carro por um mês...");
        barcoRentavelService.retornarBarcoAlugado(barco);
    }
}

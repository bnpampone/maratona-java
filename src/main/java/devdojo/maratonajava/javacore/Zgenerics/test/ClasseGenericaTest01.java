package main.java.devdojo.maratonajava.javacore.Zgenerics.test;

import main.java.devdojo.maratonajava.javacore.Zgenerics.dominio.Carro;
import main.java.devdojo.maratonajava.javacore.Zgenerics.servico.CarroRentavelService;

public class ClasseGenericaTest01 {
    public static void main(String[] args) {
        CarroRentavelService carroRentavelService = new CarroRentavelService();
        Carro carro = carroRentavelService.buscarCarroDisponivel();
        System.out.println("usando carro por um mês...");
        carroRentavelService.retornarCarroAlugado(carro);
    }
}

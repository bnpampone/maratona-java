package main.java.devdojo.maratonajava.javacore.Npolimorfismo.test;

import main.java.devdojo.maratonajava.javacore.Npolimorfismo.dominio.Computador;
import main.java.devdojo.maratonajava.javacore.Npolimorfismo.dominio.Produto;
import main.java.devdojo.maratonajava.javacore.Npolimorfismo.dominio.Tomate;
import main.java.devdojo.maratonajava.javacore.Npolimorfismo.servico.CalculadoraImposto;

public class ProdutoTest03 {
    public static void main(String[] args) {
        Produto produto = new Computador("Aspire Go 15", 3000);
        Tomate tomate = new Tomate("Tomate Italiano", 20);
        tomate.setDataValidade("11/12/2021");

        CalculadoraImposto.calcularImposto(tomate);
        CalculadoraImposto.calcularImposto(produto);
    }
}

package main.java.devdojo.maratonajava.javacore.Npolimorfismo.test;

import main.java.devdojo.maratonajava.javacore.Npolimorfismo.dominio.Computador;
import main.java.devdojo.maratonajava.javacore.Npolimorfismo.dominio.Produto;
import main.java.devdojo.maratonajava.javacore.Npolimorfismo.dominio.Tomate;

public class ProdutoTest02 {
    public static void main(String[] args) {
        Produto produto = new Computador("Aspire Go 15", 3000);
        System.out.println(produto.getNome());
        System.out.println(produto.getValor());
        System.out.println(produto.calcularImposto());
        System.out.println("=================");
        Produto produto2 = new Tomate("Tomate Italiano", 20);
        System.out.println(produto2.getNome());
        System.out.println(produto2.getValor());
        System.out.println(produto2.calcularImposto());
    }
}

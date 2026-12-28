package main.java.devdojo.maratonajava.javacore.Lclassesabstratas.test;

import main.java.devdojo.maratonajava.javacore.Lclassesabstratas.dominio.Desenvolvedor;
import main.java.devdojo.maratonajava.javacore.Lclassesabstratas.dominio.Gerente;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Gaara", 5000);
        Desenvolvedor desenvolvedor = new Desenvolvedor("Madara", 12000);
        System.out.println(gerente);
        System.out.println(desenvolvedor);
        gerente.imprime();
        desenvolvedor.imprime();
    }
}

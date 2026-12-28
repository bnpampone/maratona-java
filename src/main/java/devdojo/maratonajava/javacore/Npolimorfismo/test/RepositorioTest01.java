package main.java.devdojo.maratonajava.javacore.Npolimorfismo.test;

import main.java.devdojo.maratonajava.javacore.Npolimorfismo.repositorio.Repositorio;
import main.java.devdojo.maratonajava.javacore.Npolimorfismo.servico.RepositorioBancoDeDados;

public class RepositorioTest01 {
    public static void main(String[] args) {
        Repositorio repositorio = new RepositorioBancoDeDados();
        repositorio.salvar();
    }
}

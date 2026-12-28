package main.java.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import main.java.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Estudante;

public class EstudanteTest02 {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();


        estudante1.nome = "Midoriya";
        estudante1.idade = 15;
        estudante1.sexo = 'M';

        estudante2.nome = "Bakugo";
        estudante2.idade = 16;
        estudante2.sexo = 'M';

        estudante1.imprime();
        estudante2.imprime();
    }
}

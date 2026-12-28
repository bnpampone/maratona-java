package main.java.devdojo.maratonajava.javacore.Zgenerics.test;

import main.java.devdojo.maratonajava.javacore.Zgenerics.dominio.Barco;

import java.util.List;

public class GenericMethodsTest01 {
    public static void main(String[] args) {
        List<Barco> canoa = criarArrayComUmObjeto(new Barco("Canoa"));
        System.out.println(canoa);
    }

    private static <T> List<T> criarArrayComUmObjeto(T t){
        return List.of(t);
    }

//    private static <T extends Comparable<T>> List<T> criarArrayComUmObjeto(T t){
//        return List.of(t);
//    }

}

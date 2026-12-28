package main.java.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.test;

import main.java.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.dominio.Person;

public class BuilderPatternTest01 {
    public static void main(String[] args) {
        Person person = Person.PersonBuilder
                .builder()
                .firstName("Breno")
                .lastName("Pamponé")
                .username("bnpampone")
                .email("Stkzotakugamer@gmail.com")
                .build();

        System.out.println(person);
    }
}

package main.java.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.test;

import main.java.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.dominio.*;

public class DataTransferObjectTest01 {
    public static void main(String[] args) {
        Aircraft aircraft = new Aircraft("777");
        Country country = Country.BRAZIL;
        Currency currency = CurrencyFactory.newCurrency(Country.BRAZIL);
        Person person = Person.PersonBuilder.builder().firstName("Breno").lastName("Pamponé").build();

        ReportDto dto = ReportDto.ReportDtoBuilder.builder().aircraftName(aircraft.getName()).country(country).currency(currency).personName(person.getFirstName()).build();

        System.out.println(dto);

    }
}

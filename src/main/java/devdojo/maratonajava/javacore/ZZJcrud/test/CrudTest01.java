package devdojo.maratonajava.javacore.ZZJcrud.test;

import devdojo.maratonajava.javacore.ZZJcrud.service.AnimeService;
import devdojo.maratonajava.javacore.ZZJcrud.service.ProducerService;

import java.util.Scanner;

public class CrudTest01 {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        int option;

        while (true) {
            menu();
            option = Integer.parseInt(SCANNER.nextLine());

            if (option == 0) break;
            switch (option) {
                case 1 -> {
                    producerMenu();
                    option = Integer.parseInt(SCANNER.nextLine());
                    ProducerService.menu(option);
                }

                case 2 -> {
                    animeMenu();
                    option = Integer.parseInt(SCANNER.nextLine());
                    AnimeService.menu(option);

                }
            }
        }
    }

    private static void menu() {
        System.out.println("Type the number of your operation");
        System.out.println("1. Producer");
        System.out.println("2. Anime");
        System.out.println("0. Exit");
    }

    private static void producerMenu() {
        System.out.println("Type the number of your operation");
        System.out.println("1. Search for producer");
        System.out.println("2. Delete producer");
        System.out.println("3. Save producer");
        System.out.println("4. Update producer");
        System.out.println("9. Go back");
    }

    private static void animeMenu() {
        System.out.println("Type the number of your operation");
        System.out.println("1. Search for anime");
        System.out.println("2. Delete anime");
        System.out.println("3. Save anime");
        System.out.println("4. Update anime");
        System.out.println("9. Go back");
    }
}

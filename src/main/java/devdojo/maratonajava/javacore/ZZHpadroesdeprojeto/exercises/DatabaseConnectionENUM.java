package main.java.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.exercises;

public enum DatabaseConnectionENUM {
    INSTANCE;

    DatabaseConnectionENUM(){
        System.out.println("Connecting to database...");
    }

    public void connect(){
        System.out.println("Connected!");
    }

}


class DBAEnum{
    public static void main(String[] args) {
        DatabaseConnectionENUM connection1 = DatabaseConnectionENUM.INSTANCE;
        DatabaseConnectionENUM connection2 = DatabaseConnectionENUM.INSTANCE;

        System.out.println(connection1 == connection2);
    }
}

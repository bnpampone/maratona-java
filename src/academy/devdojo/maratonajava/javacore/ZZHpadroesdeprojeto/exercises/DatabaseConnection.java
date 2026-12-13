package academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.exercises;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class DatabaseConnection {
    private static volatile DatabaseConnection INSTANCE;
    private final String name;

    private DatabaseConnection(String name) {
        this.name = name;
    }

    public static DatabaseConnection getINSTANCE() {
        if (INSTANCE == null) {
            synchronized (DatabaseConnection.class) {
                if (INSTANCE == null) {
                    INSTANCE = new DatabaseConnection("Connected");
                }
            }
        }
        return INSTANCE;
    }


}

class DBA {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        DatabaseConnection connection1 = DatabaseConnection.getINSTANCE();
        DatabaseConnection connection2 = DatabaseConnection.getINSTANCE();

        System.out.println(connection1 == connection2);
    }
}

package devdojo.maratonajava.javacore.ZZIjdbc.repository;

import devdojo.maratonajava.javacore.ZZIjdbc.conn.ConnectionFactory;
import devdojo.maratonajava.javacore.ZZIjdbc.dominio.Producer;
import devdojo.maratonajava.javacore.ZZIjdbc.listener.CustomRowSetListener;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ProducerRepositoryRowSet {
    public static List<Producer> findByNameJdbcRowSet(String name){
        String sql = "SELECT * FROM ANIME_STORE.producer WHERE name LIKE ?;";
        List<Producer> producers = new ArrayList<>();

        try(JdbcRowSet jrs = ConnectionFactory.getJdbcRowSet()){
            jrs.addRowSetListener(new CustomRowSetListener());

            jrs.setCommand(sql); // Define a consulta SQL que o RowSet ira realizar no DB
            jrs.setString(1, String.format("%%%s%%", name));
            jrs.execute(); // Usado para buscar e nao para inserir

            while(jrs.next()){
                Producer producer = Producer.builder()
                        .id(jrs.getInt("id"))
                        .name(jrs.getString("name"))
                        .build();

                producers.add(producer);
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return producers;
    }

//    public static void updateJdbcRowSet(Producer producer){
//        String sql = "UPDATE ANIME_STORE.producer SET name=? WHERE id=?;";
//
//        try(JdbcRowSet jrs = ConnectionFactory.getJdbcRowSet()){
//
//            jrs.setCommand(sql); // Define a consulta SQL que o RowSet ira realizar no DB
//            jrs.setString(1, producer.getName());
//            jrs.setInt(2, producer.getId());
//            jrs.execute(); // Usado para buscar e nao para inserir
//
//        }catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }


    public static void updateJdbcRowSet(Producer producer){
        String sql = "SELECT * FROM ANIME_STORE.producer WHERE id=?;";

        try(JdbcRowSet jrs = ConnectionFactory.getJdbcRowSet()){
            jrs.addRowSetListener(new CustomRowSetListener());

            jrs.setCommand(sql); // Define a consulta SQL que o RowSet ira realizar no DB
            jrs.setInt(1, producer.getId());
            jrs.execute(); // Usado para buscar e nao para inserir

            if(!jrs.next()) return;
            jrs.updateString("name", producer.getName());
            jrs.updateRow();

        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateCachedRowSet(Producer producer){
        String sql = "SELECT * FROM producer WHERE id=?;";

        try(CachedRowSet crs = ConnectionFactory.getCachedRowSet();
            Connection connection = ConnectionFactory.getConnection()){
            connection.setAutoCommit(false);

            crs.setCommand(sql); // Define a consulta SQL que o RowSet ira realizar no DB
            crs.setInt(1, producer.getId());
            crs.execute(connection); // Usado para buscar e nao para inserir

            if(!crs.next()) return;
            crs.updateString("name", producer.getName());
            crs.updateRow();

//            TimeUnit.SECONDS.sleep(10);

            crs.acceptChanges();

        }catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

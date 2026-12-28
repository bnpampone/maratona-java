package devdojo.maratonajava.javacore.ZZJcrud.repository;


import devdojo.maratonajava.javacore.ZZJcrud.conn.ConnectionFactory;
import devdojo.maratonajava.javacore.ZZJcrud.dominio.Producer;
import lombok.extern.log4j.Log4j2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Log4j2

public class ProducerRepository {
    public static List<Producer> findByName(String name) {
        log.info("Finding by name '{}'", name);
        String sql = "SELECT * FROM ANIME_STORE.producer WHERE name LIKE ?;";
        List<Producer> producers = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = createPrepareStetamentFindByName(conn, name);
             ResultSet rs = ps.executeQuery()) {


            while (rs.next()) {
                Producer producer = Producer.builder().id(rs.getInt("id")).name(rs.getString("name")).build();
                producers.add(producer);
            }
        } catch (SQLException e) {
            log.error("Error while trying to update producer", e);
        }
        return producers;
    }

    private static PreparedStatement createPrepareStetamentFindByName(Connection conn, String name) throws SQLException {
        String sql = "SELECT * FROM ANIME_STORE.producer WHERE name LIKE ?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, String.format("%%%s%%", name));
        return ps;
    }

    public static void delete(int id) {
        String sql = "DELETE FROM ANIME_STORE.producer WHERE id=?;";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = createPrepareStetamentDelete(conn, id)) {
            ps.execute();
            log.info("Deleted producer '{}' in the database ", id);
        } catch (SQLException e) {
            log.error("Error while trying to delete producer '{}'", id, e);
        }
    }

    private static PreparedStatement createPrepareStetamentDelete(Connection conn, Integer id) throws SQLException {
        String sql = "DELETE FROM ANIME_STORE.producer WHERE id=?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps;
    }


    private static PreparedStatement createPrepareStetamentSave(Connection conn, Producer producer) throws SQLException {
        String sql = "INSERT INTO ANIME_STORE.producer (name) VALUES(?);";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, producer.getName());
        return ps;
    }

    public static void save(Producer producer) {
        log.info("Saving Producer = '{}'", producer);
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = createPrepareStetamentSave(conn, producer)) {
            ps.execute();
        } catch (SQLException e) {
            log.error("Error while trying to update producer '{}'", producer.getId(), e);
        }
    }

    public static Optional<Producer> findById(Integer id) {
        log.info("Finding by id '{}'", id);
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = createPrepareStetamentFindById(conn, id);
             ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) return Optional.empty();

            return Optional.of(Producer.builder().id(rs.getInt("id")).name(rs.getString("name")).build());
        } catch (SQLException e) {
            log.error("Error while trying to update producer", e);
        }
        return Optional.empty();
    }

    private static PreparedStatement createPrepareStetamentFindById(Connection conn, Integer id) throws SQLException {
        String sql = "SELECT * FROM ANIME_STORE.producer WHERE id = ?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps;
    }

    public static void update(Producer producer) {
        log.info("Updating producer  '{}'", producer);
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = updatePreparedStatementUpdate(conn, producer)) {
            ps.execute();
        } catch (SQLException e) {
            log.error("Error while trying to update producer '{}'", producer.getId(), e);
        }
    }

    private static PreparedStatement updatePreparedStatementUpdate(Connection conn, Producer producer) throws SQLException {
        String sql = "UPDATE ANIME_STORE.producer SET name=? WHERE id=?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, producer.getName());
        ps.setInt(2, producer.getId());
        return ps;
    }
}

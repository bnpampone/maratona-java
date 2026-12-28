package devdojo.maratonajava.javacore.ZZJcrud.repository;


import devdojo.maratonajava.javacore.ZZJcrud.conn.ConnectionFactory;
import devdojo.maratonajava.javacore.ZZJcrud.dominio.Anime;
import devdojo.maratonajava.javacore.ZZJcrud.dominio.Producer;
import lombok.extern.log4j.Log4j2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Log4j2

public class AnimeRepository {
    public static List<Anime> findByName(String name) {
        log.info("Finding by name '{}'", name);
        String sql = "SELECT * FROM ANIME_STORE.anime WHERE name LIKE ?;";
        List<Anime> animes = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = createPrepareStetamentFindByName(conn, name);
             ResultSet rs = ps.executeQuery()) {


            while (rs.next()) {
                Producer producer = Producer.builder()
                        .name(rs.getString("producer_name"))
                        .id(rs.getInt("producer_id"))
                        .build();

                Anime anime = Anime.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .episodes(rs.getInt("episodes"))
                        .producer(producer)
                        .build();
                animes.add(anime);
            }
        } catch (SQLException e) {
            log.error("Error while trying to update anime", e);
        }
        return animes;
    }

    private static PreparedStatement createPrepareStetamentFindByName(Connection conn, String name) throws SQLException {
        String sql = "SELECT a.id, a.name, a.episodes, a.producer_id, p.name as 'producer_name' FROM ANIME_STORE.anime a inner join ANIME_STORE.producer p on a.producer_id = p.id WHERE a.name LIKE ?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, String.format("%%%s%%", name));
        return ps;
    }

    public static void delete(int id) {
        String sql = "DELETE FROM ANIME_STORE.anime WHERE id=?;";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = createPrepareStetamentDelete(conn, id)) {
            ps.execute();
            log.info("Deleted anime '{}' in the database ", id);
        } catch (SQLException e) {
            log.error("Error while trying to delete anime '{}'", id, e);
        }
    }

    private static PreparedStatement createPrepareStetamentDelete(Connection conn, Integer id) throws SQLException {
        String sql = "DELETE FROM ANIME_STORE.anime WHERE id=?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps;
    }


    private static PreparedStatement createPrepareStetamentSave(Connection conn, Anime anime) throws SQLException {
        String sql = "INSERT INTO ANIME_STORE.anime (name, episodes, producer_id) VALUES(?, ?, ?);";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, anime.getName());
        ps.setInt(2, anime.getEpisodes());
        ps.setInt(3, anime.getProducer().getId());
        return ps;
    }

    public static void save(Anime anime) {
        log.info("Saving Anime = '{}'", anime);
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = createPrepareStetamentSave(conn, anime)) {
            ps.execute();
        } catch (SQLException e) {
            log.error("Error while trying to update anime '{}'", anime.getId(), e);
        }
    }

    public static Optional<Anime> findById(Integer id) {
        log.info("Finding by id '{}'", id);
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = createPrepareStetamentFindById(conn, id);
             ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) return Optional.empty();

            Producer producer = Producer.builder()
                    .name(rs.getString("producer_name"))
                    .id(rs.getInt("producer_id"))
                    .build();

            Anime anime = Anime.builder()
                    .id(rs.getInt("id"))
                    .name(rs.getString("name"))
                    .episodes(rs.getInt("episodes"))
                    .producer(producer)
                    .build();

            return Optional.of(anime);
        } catch (SQLException e) {
            log.error("Error while trying to update anime", e);
        }
        return Optional.empty();
    }

    private static PreparedStatement createPrepareStetamentFindById(Connection conn, Integer id) throws SQLException {
        String sql = "SELECT a.id, a.name, a.episodes, a.producer_id, p.name as 'producer_name' FROM ANIME_STORE.anime a inner join ANIME_STORE.producer p on a.producer_id = p.id WHERE a.id LIKE ?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps;
    }

    public static void update(Anime anime) {
        log.info("Updating anime  '{}'", anime);
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = updatePreparedStatementUpdate(conn, anime)) {
            ps.execute();
        } catch (SQLException e) {
            log.error("Error while trying to update anime '{}'", anime.getId(), e);
        }
    }

    private static PreparedStatement updatePreparedStatementUpdate(Connection conn, Anime anime) throws SQLException {
        String sql = "UPDATE ANIME_STORE.anime SET name= ?, episodes = ?  WHERE id=?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, anime.getName());
        ps.setInt(2, anime.getEpisodes());
        ps.setInt(3, anime.getId());
        return ps;
    }
}

package devdojo.maratonajava.javacore.ZZIjdbc.test;

import devdojo.maratonajava.javacore.ZZIjdbc.dominio.Producer;
import devdojo.maratonajava.javacore.ZZIjdbc.repository.ProducerRepositoryRowSet;
import devdojo.maratonajava.javacore.ZZIjdbc.service.ProducerServiceRowSet;
import lombok.extern.log4j.Log4j2;

import java.util.List;

@Log4j2

public class ConnectionFactoryTest02 {
    public static void main() {
        Producer producerToUpdate = Producer.builder().id(2).name("MadHouse").build();
//        ProducerServiceRowSet.updateJdbcRowSet(producerToUpdate);
        log.info("-----------------");
//        List<Producer> producers = ProducerRepositoryRowSet.findByNameJdbcRowSet("");
//        log.info(producers);
        ProducerServiceRowSet.updateCachedRowSet(producerToUpdate);

    }
}

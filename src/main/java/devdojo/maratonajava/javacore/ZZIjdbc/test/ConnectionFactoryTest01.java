package devdojo.maratonajava.javacore.ZZIjdbc.test;

import devdojo.maratonajava.javacore.ZZIjdbc.dominio.Producer;
import devdojo.maratonajava.javacore.ZZIjdbc.service.ProducerService;
import lombok.extern.log4j.Log4j2;

import java.util.List;

@Log4j2

public class ConnectionFactoryTest01 {
    public static void main() {
        Producer producer = Producer.builder().name("Studio Deen").build();
        Producer producerToUpdate = Producer.builder().id(2).name("MadHouse").build();
//        ProducerService.save(producer);
//        ProducerService.delete(53);
//        ProducerService.update(producerToUpdate);
//        List<Producer> producers = ProducerService.findAll();
//        List<Producer> producers = ProducerService.findByName("NHK");
//    log.info("Producers found '{}'", producers);
//        ProducerService.showProducerMetaData();
//        ProducerService.showDriverMetaData();
//        ProducerService.showTypeScrollWorking();
//        List<Producer> producers = ProducerService.findByNameAndUpdateToUpperCase("madHOUSE");
//        List<Producer> producers = ProducerService.findByNameAndInsertWhenNotFound("A-1");
//        log.info("Producers found '{}'", producers);
//        ProducerService.findByNameAndDelete("A-1");
//        List<Producer> producers = ProducerService.findByNamePreparedStatement("o");
//        log.info("Producers found '{}'", producers);
//    ProducerService.updatePreparedStatement(producerToUpdate);
        List<Producer> producers = ProducerService.findByNameCallableStatement("sasa");
        log.info("Producers found '{}'", producers);
    }
}

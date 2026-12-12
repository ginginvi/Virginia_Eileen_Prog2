import Uebung7.Order;
import Uebung7.OrderProzessor;
import Uebung7.Product;
import Uebung7.exceptions.OrderProcessingException;
import Uebung7.exceptions.OutOfStockException;
import Uebung7.status;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderProcessorTest {
    @Test
    @org.junit.jupiter.api.Order(1) //muss aussgeschrieben werden kurz @Order funktioniert nicht komplett, da wir eine eigene Klasse Order haben
    void testSuccessfulOrderProcessing() throws InterruptedException {
        Product product = new Product(11, "Seaweed", 1.66, 10);
        Order order = new Order(1, product, 5, status.NEW);
        OrderProzessor process = new OrderProzessor(order);
        process.start();
        process.join();
        assertEquals(status.COMPLETED, order.getStatus());
        assertEquals(5, product.getStockQuantity());
    }


    //Test für Fehlerfall nicht genügen Lagerbestand
    @Test
    @org.junit.jupiter.api.Order(2)
    void testUnsuccessfulOrderProcessing() throws InterruptedException, OutOfStockException {
        Product product = new Product(11, "Seaweed", 1.66, 4);
        Order order = new Order(1, product, 5, status.NEW);
        OrderProzessor process = new OrderProzessor(order);
        process.start();
        process.join();
        assertEquals(status.FAILED, order.getStatus());
    }
}

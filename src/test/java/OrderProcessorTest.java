import Uebung7.Order;
import Uebung7.OrderProzessor;
import Uebung7.Product;
import Uebung7.exceptions.OrderProcessingException;
import Uebung7.exceptions.OutOfStockException;
import Uebung7.status;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Es wird die OrderProcessorKlasse getestet.
 * @author virginiaduering + eileenkoch
 * @version 1
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderProcessorTest {
    /**
     * Als erstes wird gebrüft, ob eine Order erfolgreich abgearbeitet werden kann.
     * @throws InterruptedException wird geworfen, wenn prozess unterbrochen wird während dem join.
     */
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

    /**
     * Im 2.Test wird geprüft, wie mit fehlgeschlagenen bestellungen umgegangen wird.
     * @throws InterruptedException wird geworfen, wenn prozess unterbrochen wird während dem join.
     */
    //Test für Fehlerfall nicht genügen Lagerbestand
    @Test
    @org.junit.jupiter.api.Order(2)
    void testUnsuccessfulOrderProcessing() throws InterruptedException {
        Product product = new Product(11, "Seaweed", 1.66, 4);
        Order order = new Order(2, product, 5, status.NEW);
        OrderProzessor process = new OrderProzessor(order);
        process.start();
        process.join();
        assertEquals(status.FAILED, order.getStatus());
        assertEquals(4, product.getStockQuantity());
    }

    /**
     * Im 3.Test wird gezeigt, dass mehrere Orders parallel laufen können.
     * @throws InterruptedException wird geworfen, wenn prozess unterbrochen wird während dem join.
     */
    @Test
    @org.junit.jupiter.api.Order(3)
    void testParallelOrders() throws InterruptedException {
        Product product = new Product(11, "Seaweed", 1.66, 10);
        Product product2 = new Product(10, "Lebkuchen", 1.66, 10);
        Order order1 = new Order(3, product, 5, status.NEW);
        Order order2 = new Order(4, product2, 5, status.NEW);
        Order order3 = new Order(5, product, 7, status.NEW);
        OrderProzessor process1 = new OrderProzessor(order1);
        OrderProzessor process2 = new OrderProzessor(order2);
        OrderProzessor process3 = new OrderProzessor(order3);
        process1.start();
        process2.start();
        process3.start();
        process1.join();
        process2.join();
        process3.join();
        assertEquals(status.COMPLETED, order1.getStatus());
        assertEquals(status.COMPLETED, order2.getStatus());
        assertEquals(status.FAILED, order3.getStatus());
    }
}

import Uebung7.Order;
import Uebung7.OrderProzessor2;
import Uebung7.Product;
import Uebung7.status;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderProcessorTest {
    @Test
    void testSuccessfulOrderProcessing() throws InterruptedException {
        Product product = new Product(11, "Seaweed", 1.66, 10);
        Order order = new Order(1, product, 5, status.NEW);
        OrderProzessor2 process = new OrderProzessor2(order);
        process.start();
        process.join();
        assertEquals(status.COMPLETED, order.getStatus());
        assertEquals(5, product.getStockQuantity());
    }
}

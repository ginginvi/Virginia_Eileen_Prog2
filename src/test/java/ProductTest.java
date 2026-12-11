import Uebung7.Product;
import Uebung7.exceptions.OutOfStockException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    @Test
    void testReduceStockSuccess() throws OutOfStockException{
        Product product = new Product(1,"Mochi",1.99, 5);
        product.reduceStock(2);
        assertEquals(3, product.getStockQuantity());
    }
    @Test
    void testReduceStockOutOfStockException(){
        Product product = new Product(2,"Pocky",4.56,7);
        assertThrows(OutOfStockException.class, () -> product.reduceStock(8));
        assertEquals(7, product.getStockQuantity());
    }
}

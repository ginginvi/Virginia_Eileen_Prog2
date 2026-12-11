import Uebung7.Product;
import Uebung7.exceptions.OutOfStockException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Klasse zum Testen von Product Methoden und Exceptions
 * @author virginiaduering
 * @version 1
 */
public class ProductTest {
    /**
     * Tested die Methode reduceStock
     * @throws OutOfStockException wenn mehr aus dem Lager genommen wird als im Lager drin ist.
     */
    @Test
    void testReduceStockSuccess() throws OutOfStockException{
        Product product = new Product(1,"Mochi",1.99, 5);
        product.reduceStock(2);
        assertEquals(3, product.getStockQuantity());
    }

    /**
     * Tested die OutOfStockException mit der Methode ReduceStock
     */
    @Test
    void testReduceStockOutOfStockException(){
        Product product = new Product(2,"Pocky",4.56,7);
        assertThrows(OutOfStockException.class, () -> product.reduceStock(8));
        assertEquals(7, product.getStockQuantity());
    }
}

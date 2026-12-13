package Uebung7;

import Uebung7.exceptions.OrderProcessingException;
import Uebung7.exceptions.OutOfStockException;

/**
 * Die Klasse ist der Bearbeitungsprozess von Order und erbt von Threads.
 * @author eileen
 * @version 1
 */
public class OrderProzessor extends Thread {
    private Order order;
    public OrderProzessor(Order order) {   //Konstruktor ist neuer Thread
        this.order = order;
    }

    /**
     * Die run-Methode startet den Thread und führt Methoden der Order-Klasse aus.
     * Je nachdem wie die Order bearbeitet werden konnte wird eine Nachricht ausgegeben.
     */
    @Override
    public void run() {
        try{
            order.setStatus(status.PROCESSING);
            Thread.sleep(2000);
            order.getProduct().reduceStock(order.getQuantity());
            order.setStatus(status.COMPLETED);
        }catch(OutOfStockException | InterruptedException e){
            System.out.println("Problem: "+e.getMessage());
            try {
                order.setStatus(status.FAILED);
                throw new OrderProcessingException("");
            }catch (OrderProcessingException ope){
                System.out.println("Die Order: "+order.getOrderId() + " mit dem Produkt: " +order.getProduct().getName() + ", konnte nicht abgeschlossen werden.");
            }
        }
        if(order.getStatus() == status.COMPLETED){
            System.out.println("Order " +order.getOrderId()+" completed");
        }
    }
}

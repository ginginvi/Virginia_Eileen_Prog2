package Uebung7;

import Uebung7.exceptions.OrderProcessingException;
import Uebung7.exceptions.OutOfStockException;

public class OrderProzessor2 extends Thread {
    private Order order;
    public OrderProzessor2 (Order order) {   //Konstruktor ist neuer Thread
        this.order = order;
    }

    @Override
    public void run() {
        try{
            order.setStatus(status.PROCESSING);
            Thread.sleep(2000);
            order.getProduct().reduceStock(order.getQuantity());
            order.setStatus(status.COMPLETED);
            System.out.println("Order completed"); //nur zum testen
        }catch(OutOfStockException | InterruptedException e){
            //order.setStatus(status.FAILED);
            //System.out.println("Die Order: "+order.getOrderId() + " mit dem Produkt: " +order.getProduct().getName() + " konnte nicht abgeschlossen werden.");
            System.out.println("Problem: "+e.getMessage());
            try {
                throw new OrderProcessingException("Die Order: " + order.getOrderId() + " mit dem Produkt: " + order.getProduct().getName() + " konnte nicht abgeschlossen werden.");
            }catch (OrderProcessingException ope){
                System.out.println("Die Order: "+order.getOrderId() + " mit dem Produkt: " +order.getProduct().getName() + " konnte nicht abgeschlossen werden.");
                order.setStatus(status.FAILED);
            }
        }
    }
}

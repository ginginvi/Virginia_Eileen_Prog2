package Uebung7;

import Uebung7.exceptions.OrderProcessingException;
import Uebung7.exceptions.OutOfStockException;

public class OrderProcessor extends Thread{
    private Order order;

    public OrderProcessor(Order order){
        this.order = order;
    }
    private void ProcessOrder() throws OrderProcessingException{
        if(order == null || order.getProduct() == null){
            throw new OrderProcessingException("Die Order konnte nicht bearbeitet werden.");
        }
        try{
            order.setStatus(status.PROCESSING);
            Thread.sleep(2000);
            order.getProduct().reduceStock(order.getQuantity());
            order.setStatus(status.COMPLETED);
        }catch(OutOfStockException e){
            throw new OrderProcessingException("");
        }catch(InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new OrderProcessingException("");
        }
    }

    @Override
    public void run() {
        try{ProcessOrder();
        }catch(OrderProcessingException e){
            order.setStatus(status.FAILED);
        }
    }
}

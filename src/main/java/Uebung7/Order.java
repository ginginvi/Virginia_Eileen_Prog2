package Uebung7;


import Uebung7.exceptions.OrderProcessingException;

/**
 * Diese Klasse erstellt ein Objekt für Order.
 * @author eileen
 * @version 1
 */
public class Order {
    private int orderId;
    private Product product;
    private int quantity;
    private status status;

    /**
     * Der Konstruktor für Instanzen von Order.
     * @param orderId id der Order
     * @param product ein Produkt der Klasse Product
     * @param quantity Anzahl des Produkts
     * @param status Status der Order
     */
    public Order(int orderId, Product product, int quantity, status status) {
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
        this.status = status;
    }

    /**
     * Diese Methode berechnet den gesamten Preis einer Order, indem es die Anzahl der bestellten Produkte
     * (quantity) mit dem Preis des jeweiligen Produkts multipliziert.
     * @return gesamtPreis
     */
    public double gesamtPreis(){
        return quantity * product.getPrice();
    }

    /**
     * Methode ermöglicht die änderung des Status der Order.
     * @param status der Status der Order
     */
    public void setStatus(status status) {
        this.status = status;
    }

    /**
     * Getter-Methoden für Attribute
     * @return status
     */
    public status getStatus() {
        return status;
    }
    /**
     * Getter-Methoden für Attribute
     * @return quantity
     */
    public int getQuantity(){
        return quantity;
    }
    /**
     * Getter-Methoden für Attribute
     * @return product
     */
    public Product getProduct() {
        return product;
    }
    /**
     * Getter-Methoden für Attribute
     * @return orderId
     */
    public int getOrderId() {
        return orderId;
    }
}

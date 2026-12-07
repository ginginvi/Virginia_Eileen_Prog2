package Uebung7;

import Uebung7.exceptions.OutOfStockException;

/**
 *Diese Klasse erstellt ein Object für ein Produkt.
 * @author virginiaduering
 * @version 1
 */
public class Product {
    private int id;
    private String name;
    private double price;
    private int stockQuantity;

    /**
     * Der Konstruktor zum erstellen einer Instanz
     * @param id eine ID
     * @param name Name des Produkts
     * @param price Preis des Produkts
     * @param stockQuantity Wie viele Produkte noch auf Lager sind
     */
    public Product(int id, String name, double price, int stockQuantity){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    /**
     * Diese Methode zieht eine anzahl von stockQuantity ab.
     * @param amount die zahl die abgezogen wird
     * @throws OutOfStockException erbt von Exception und wird geworfen wenn mehr abgezogen wird als auf Lager ist.
     */
    public synchronized void reduceStock(int amount)throws OutOfStockException{
        if(amount<= 0){
            throw new IllegalArgumentException("Menge muss größer als 0 sein.");
        }
        if(amount > stockQuantity){
            throw new OutOfStockException("Nicht genügend Lagerbestand für "+name);
        }
         this.stockQuantity -= amount;
    }

    /**
     * Getter-Methode für ID
     * @return id
     */
    public int getId(){return id;}

    /**
     * Getter-Methode für Name
     * @return name
     */
    public String getName(){return name;}

    /**
     * Getter-Methode für Preis
     * @return price
     */
    public double getPrice(){return price;}

    /**
     * Getter-Methode für Lagerbestand
     * @return stockQuantity
     */
    public int getStockQuantity(){return stockQuantity;}

}

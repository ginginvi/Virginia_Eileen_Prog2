package Uebung7.exceptions;

/**
 * Eine Klasse die eine eigene checked Exception wirft, wenn eine Bestellung fehlschlägt.
 * @author virginiaduering
 * @version 1
 */
public class OrderProcessingException extends Exception{
    public OrderProcessingException(String message){
        super(message);
    }
}

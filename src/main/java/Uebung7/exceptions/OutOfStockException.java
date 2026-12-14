package Uebung7.exceptions;

/**
 * Eine Klasse die eine eigene checked Exception wirft, wenn mehr bestellt wird als auf Lager ist.
 *  @author virginiaduering
 *  @version 1
 */
public class OutOfStockException extends Exception{
    public OutOfStockException(String message){super(message);}
}

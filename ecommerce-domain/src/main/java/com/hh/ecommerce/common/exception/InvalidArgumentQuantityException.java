package com.hh.ecommerce.common.exception;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque une quantité invalide a été fournie. 
 */
public class InvalidArgumentQuantityException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = -2097528288653723831L;

    /**
     * Constructeur.
     * 
     * @param quantity int
     */
    public InvalidArgumentQuantityException(int quantity) {
        super("La quantité '%d' fournie est invalide.".formatted(quantity), "INVALID_ARGUMENT_QUANTITY");
    }
}

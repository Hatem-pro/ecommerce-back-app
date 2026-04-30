package com.hh.ecommerce.common.exception;

public class InvalidArgumentQuantityException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = -2097528288653723831L;

    public InvalidArgumentQuantityException(int quantity) {
        super("La quantité '%d' fournie est invalide.".formatted(quantity), "INVALID_ARGUMENT_QUANTITY");
    }
}

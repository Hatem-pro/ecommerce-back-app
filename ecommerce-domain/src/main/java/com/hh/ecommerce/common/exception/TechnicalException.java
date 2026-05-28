package com.hh.ecommerce.common.exception;

/**
 * Toutes les erreurs techniques génèrent une BusinessException. 
 */
public class TechnicalException extends RuntimeException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    private final String code;
    
    /**
     * Constructeur.
     * 
     * @param message {@link String}
     * @param code {@link String}
     */
    protected TechnicalException(String message, String code) {
        super(message);
        this.code = code;
    }
    
    /**
     * Getter du code.
     * 
     * @return {@link String}
     */
    public String getCode() {
        return code;
    }
}

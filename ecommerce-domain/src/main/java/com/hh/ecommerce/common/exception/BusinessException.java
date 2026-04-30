package com.hh.ecommerce.common.exception;

public abstract class BusinessException extends RuntimeException {

    /** serialVersionUID */
    private static final long serialVersionUID = 1L;
    
    private final String code;
    
    protected BusinessException(String message, String code) {
        super(message);
        this.code = code;
    }
    
    public String getCode() { return code; }
}

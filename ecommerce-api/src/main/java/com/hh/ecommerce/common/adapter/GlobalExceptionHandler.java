package com.hh.ecommerce.common.adapter;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hh.ecommerce.common.exception.BusinessException;
import com.hh.ecommerce.common.exception.InvalidArgumentQuantityException;
import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.exception.InvalidProductPriceException;
import com.hh.ecommerce.product.exception.InvalidProductQuantityException;
import com.hh.ecommerce.product.exception.MissingProductDataException;
import com.hh.ecommerce.product.exception.ProductCodeAlreadyExistsException;
import com.hh.ecommerce.product.exception.ProductNameAlreadyExistsException;
import com.hh.ecommerce.user.exception.InvalidCartQuantityException;
import com.hh.ecommerce.user.exception.MissingUserDataException;
import com.hh.ecommerce.user.exception.UserEmailAlreadyExistsException;
import com.hh.ecommerce.user.exception.UserNotFoundException;

/**
 * Classe permettant d'uniformiser les reponses des APIs en cas d'erreur.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Intercepte les {@link BusinessException}
     * 
     * @param e {@link BusinessException}
     * @return ResponseEntity<ProblemDetail>
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ProblemDetail> handleProductException(BusinessException e) {
       
        var httpStatus = switch (e) {
        case ProductCodeAlreadyExistsException ex -> HttpStatus.CONFLICT;
        case ProductNameAlreadyExistsException ex -> HttpStatus.CONFLICT;
        case UserEmailAlreadyExistsException ex -> HttpStatus.CONFLICT;
        case ProductNotFoundException ex -> HttpStatus.NOT_FOUND;
        case MissingProductDataException ex -> HttpStatus.BAD_REQUEST;
        case MissingUserDataException ex -> HttpStatus.BAD_REQUEST;
        case InvalidProductPriceException ex -> HttpStatus.BAD_REQUEST;
        case InvalidProductQuantityException ex -> HttpStatus.BAD_REQUEST;
        case InvalidArgumentQuantityException ex -> HttpStatus.BAD_REQUEST;
        case InvalidCartQuantityException ex -> HttpStatus.BAD_REQUEST;
        case UserNotFoundException ex -> HttpStatus.NOT_FOUND;
        default -> HttpStatus.INTERNAL_SERVER_ERROR;
    };
        
        var problem = ProblemDetail.forStatusAndDetail(
                httpStatus, 
                e.getMessage()
        );
        
        problem.setTitle("Règle métier violée");
        problem.setProperty("code", e.getCode());
       
       return ResponseEntity
               .status(httpStatus)
               .body(problem);
    }
}

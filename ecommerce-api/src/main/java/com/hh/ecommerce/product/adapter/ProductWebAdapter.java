package com.hh.ecommerce.product.adapter;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.hh.ecommerce.product.dto.CreateProductRequestDto;
import com.hh.ecommerce.product.dto.ProductDto;
import com.hh.ecommerce.product.dto.UpdateQuantityRequestDto;
import com.hh.ecommerce.product.mapper.CreateProductRequestMapper;
import com.hh.ecommerce.product.mapper.ProductDtoMapper;
import com.hh.ecommerce.product.port.input.ICreateProduct;
import com.hh.ecommerce.product.port.input.IDeleteProduct;
import com.hh.ecommerce.product.port.input.IGetProducts;
import com.hh.ecommerce.product.port.input.IUpdateStockProduct;

@Component
public class ProductWebAdapter {

    private ICreateProduct createProductPort;
    
    private IGetProducts getProductsPort; 
    
    private IUpdateStockProduct updateStockProductPort;
    
    private IDeleteProduct deleteProductPort;
    
    private CreateProductRequestMapper createProductRequestMapper;
    
    private ProductDtoMapper productMapper;
    
    public ProductWebAdapter(
            ICreateProduct createProductPort, 
            IGetProducts getProductsPort, 
            IUpdateStockProduct updateStockProductPort, 
            IDeleteProduct deleteProductPort,
            CreateProductRequestMapper createProductRequestMapper,
            ProductDtoMapper productMapper) {
        
        this.createProductPort = createProductPort;
        this.getProductsPort = getProductsPort;
        this.updateStockProductPort = updateStockProductPort;
        this.deleteProductPort = deleteProductPort;
        this.createProductRequestMapper = createProductRequestMapper;
        this.productMapper = productMapper;
    }
    
    
    public ProductDto createProduct(CreateProductRequestDto createProductRequestDto) {
        
        var createProductCommand = createProductRequestMapper.toModel(createProductRequestDto);
        var productOut = createProductPort.createProduct(createProductCommand);
        return productMapper.toDto(productOut);
    }


    public List<ProductDto> get() {
        
        var catalogue = getProductsPort.get();
        return productMapper.toDtos(catalogue);
    }


    public void delete(UUID internalReference) {

        deleteProductPort.delete(internalReference);
    }


    public void increaseStock(UUID internalReference, UpdateQuantityRequestDto updateQuantityRequestDto) {

        updateStockProductPort.increaseStock(internalReference, updateQuantityRequestDto.delta());
    }
    
    public void decreaseStock(UUID internalReference, UpdateQuantityRequestDto updateQuantityRequestDto) {

        updateStockProductPort.decreaseStock(internalReference, updateQuantityRequestDto.delta());
    }
}

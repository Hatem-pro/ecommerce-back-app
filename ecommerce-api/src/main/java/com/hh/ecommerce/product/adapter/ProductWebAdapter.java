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

/**
 * Adapteur permettant la liaison entre la couche API et la couche APPLICATION pour les cas
 * d'utilisations liés aux Produits.
 */
@Component
public class ProductWebAdapter {

    private ICreateProduct createProductPort;
    
    private IGetProducts getProductsPort; 
    
    private IUpdateStockProduct updateStockProductPort;
    
    private IDeleteProduct deleteProductPort;
    
    private CreateProductRequestMapper createProductRequestMapper;
    
    private ProductDtoMapper productMapper;
    
    /**
     * Constructeur.
     * 
     * @param createProductPort {@link ICreateProduct}
     * @param getProductsPort {@link IGetProducts}
     * @param updateStockProductPort {@link IUpdateStockProduct}
     * @param deleteProductPort {@link IDeleteProduct}
     * @param createProductRequestMapper {@link CreateProductRequestMapper}
     * @param productMapper {@link ProductDtoMapper}
     */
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
    
    /**
     * Adapteur pour le cas d'utilisation : Création d'un produit.
     * 
     * @param createProductRequestDto : {@link CreateProductRequestDto}
     * @return {@link ProductDto}
     */
    public ProductDto createProduct(CreateProductRequestDto createProductRequestDto) {
        
        var createProductCommand = createProductRequestMapper.toModel(createProductRequestDto);
        var productOut = createProductPort.createProduct(createProductCommand);
        return productMapper.toDto(productOut);
    }

    /**
     * Adapteur pour le cas d'utilisation : Récupération du catalogue produit.
     * 
     * @return Liste de {@link ProductDto}
     */
    public List<ProductDto> get() {
        
        var catalogue = getProductsPort.get();
        return productMapper.toDtos(catalogue);
    }

    /**
     * Adapteur pour le cas d'utilisation : Supression d'un produit par 'internalReference'.
     * 
     * @param internalReference {@link UUID}
     */
    public void delete(UUID internalReference) {

        deleteProductPort.delete(internalReference);
    }

    /**
     * Adapteur pour le cas d'utilisation : Augmentation du stocke d'un produit.
     * 
     * @param internalReference {@link UUID}
     * @param updateQuantityRequestDto {@link UpdateQuantityRequestDto}
     */
    public void increaseStock(UUID internalReference, UpdateQuantityRequestDto updateQuantityRequestDto) {

        updateStockProductPort.increaseStock(internalReference, updateQuantityRequestDto.delta());
    }
    
    /**
     * Adapteur pour le cas d'utilisation : Diminution du stocke d'un produit.
     * 
     * @param internalReference {@link UUID}
     * @param updateQuantityRequestDto {@link UpdateQuantityRequestDto}
     */
    public void decreaseStock(UUID internalReference, UpdateQuantityRequestDto updateQuantityRequestDto) {

        updateStockProductPort.decreaseStock(internalReference, updateQuantityRequestDto.delta());
    }
}

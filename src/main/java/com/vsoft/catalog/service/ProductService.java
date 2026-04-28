package com.vsoft.catalog.service;

import com.vsoft.catalog.entity.ProductEntity;
import com.vsoft.catalog.model.Product;
import com.vsoft.catalog.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ModelMapper modelMapper;

    public Product getProductById(String id) {

        ProductEntity entity = productRepository.findById(id).get();

        return modelMapper.map(entity, Product.class);
    }

    public Product addProduct(Product product) {

        ProductEntity entity = modelMapper.map(product, ProductEntity.class);

        ProductEntity newEntity = productRepository.save(entity);

        return modelMapper.map(newEntity, Product.class);
    }

    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }

    public Product updateProduct(Product product){

        ProductEntity entity = productRepository.findById(product.getId()).get();

        ProductEntity updatedEntity = modelMapper.map(entity, ProductEntity.class);

        ProductEntity updateObj = productRepository.save(updatedEntity);

        return modelMapper.map(updateObj, Product.class);
    }
    public List<Product> getAllProducts() {
        List<ProductEntity> list = productRepository.findAll();

        return list.stream().map(entity -> {
            return modelMapper.map(entity, Product.class);
        }).toList();
    }

}

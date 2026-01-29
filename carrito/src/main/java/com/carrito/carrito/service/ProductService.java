package com.carrito.carrito.service;

import com.carrito.carrito.dto.SaveProductDto;
import com.carrito.carrito.model.Product;
import com.carrito.carrito.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ProductService {
  private final ProductRepository productRepository;
  public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }
  public ArrayList<Product> saveProducto(SaveProductDto saveProductDto) {
    int idNew = productRepository.findLastId()+1;
    Product product = Product.builder()
                    .id(idNew)
            .name(saveProductDto.getName())
            .price(saveProductDto.getPrice())
            .description(saveProductDto.getDescription())
            .urlImage(saveProductDto.getUrlImage())
            .build();
    productRepository.save(product);
    return productRepository.findAll();
  }
}

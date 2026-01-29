package com.carrito.carrito.repository;

import com.carrito.carrito.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Optional;

@Repository

public class ProductRepository {
  ArrayList<Product> productList = new ArrayList<>();
  public Product save(Product product) {
    productList.add(product);
    return product;
  }

  public int findLastId() {
    return productList.size()==0 ? 0:
      productList.get(productList.size()-1).getId();
  }
  public ArrayList<Product> findAll() {
    return productList;
  }
}

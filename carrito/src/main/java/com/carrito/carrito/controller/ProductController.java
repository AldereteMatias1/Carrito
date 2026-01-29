package com.carrito.carrito.controller;

import com.carrito.carrito.dto.SaveProductDto;
import com.carrito.carrito.model.Product;
import com.carrito.carrito.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.function.EntityResponse;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class ProductController {
  private final ProductService productService;
  public ProductController(ProductService productService) {
    this.productService = productService;
  }
  @PostMapping("/product")
  public ResponseEntity<ArrayList<Product>> saveProduct(@RequestBody @Valid SaveProductDto saveProductDto) {
    ArrayList<Product> products = productService.saveProducto(saveProductDto);
    URI location = URI.create("/api/product/");
    return ResponseEntity.created(location).body(products);
  }
}

package com.carrito.carrito.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
  private int id;
  private String name;
  private double price;
  private String description;
  private String urlImage;
}

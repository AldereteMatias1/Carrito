package com.carrito.carrito.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SaveProductDto {
  @NotBlank(message="El nombre debe incluirse") @NotEmpty
  private String name;
  @NotNull(message="El precio debe incluirse")
  @Positive
  private double price;
  @NotBlank(message = "La descripcion es necesaria")
  private String description;
  @NotBlank(message = "La img es necesaria")
  private String urlImage;
}

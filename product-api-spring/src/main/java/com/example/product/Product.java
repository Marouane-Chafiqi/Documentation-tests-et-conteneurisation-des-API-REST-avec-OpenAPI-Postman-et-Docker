package com.example.product;
import jakarta.persistence.*;
@Entity @Table(name = "products")
public class Product {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
  public String name;
  public Double price;
}

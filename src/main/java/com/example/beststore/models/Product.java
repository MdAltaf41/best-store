package com.example.beststore.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Product name must not be empty")
    private String name;
    private String brand;
    private String category;

    @NotNull(message = "Price must not be null")
    @Positive(message = "Price must be greater than 0")
    private double price;

    @Column(columnDefinition = "TEXT")
    private String description;
    private Date createdAt;
//    private String imageFileName;

}

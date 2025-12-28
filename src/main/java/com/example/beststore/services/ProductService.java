package com.example.beststore.services;

import com.example.beststore.models.Product;
import com.example.beststore.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    public List<Product> showProductList() {
        return productRepository.findAll();
    }

    public Product showProductById(int id) {
        Optional<Product> productOpt = productRepository.findById(id);
        return productOpt.orElseThrow(() -> new RuntimeException("Product not found with Id: " + id));
    }

    public String createProduct(Product product) {
        Product newProduct = new Product();
        newProduct.setName(product.getName());
        newProduct.setBrand(product.getBrand());
        newProduct.setCategory(product.getCategory());
        newProduct.setPrice(Double.parseDouble(String.valueOf(product.getPrice())));
        newProduct.setDescription(product.getDescription());
        newProduct.setCreatedAt(product.getCreatedAt());

        productRepository.save(newProduct);
        return "Product Created Successfully!!!";
    }

    public String updateProduct(Product product) {
        Optional<Product> productOpt = productRepository.findById(product.getId());
        if (productOpt.isEmpty()) {
            return "Product not found with Id: " + product.getId();
        }
        Product existingProduct = productOpt.get();
        existingProduct.setName(product.getName());
        existingProduct.setBrand(product.getBrand());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setPrice(Double.parseDouble(String.valueOf(product.getPrice())));
        existingProduct.setDescription(product.getDescription());
        existingProduct.setCreatedAt(product.getCreatedAt());
        productRepository.save(existingProduct);

        return "Product updated successfully with Id: " + product.getId();
    }

    public String deleteProductById(int id) {
        Optional<Product> productOpt = productRepository.findById(id);
        if (productOpt.isEmpty()) {
            return "Product not found with Id: " + id;
        }
        Product product = productOpt.get();
        productRepository.delete(product);
        return "Product with id: " +id+ " deleted successfully!" ;
    }
}

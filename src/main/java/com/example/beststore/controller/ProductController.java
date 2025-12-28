package com.example.beststore.controller;

import com.example.beststore.models.Product;
import com.example.beststore.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping({"","/"})
    public List<Product> showProductList(){
        return productService.showProductList();
    }

    @GetMapping("/{id}")
    public Product showProductById(@PathVariable int id){
        return productService.showProductById(id);
    }

    @PostMapping("/create")
    public String createProduct(@RequestBody Product product){
        return productService.createProduct(product);
    }

    @PutMapping("/update")
    public String updateProduct(@RequestBody Product product){
        return productService.updateProduct(product);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteProductById(@PathVariable int id){
        return productService.deleteProductById(id);
    }

}

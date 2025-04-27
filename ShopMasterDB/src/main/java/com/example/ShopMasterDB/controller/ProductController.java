package com.example.ShopMasterDB.controller;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public String showAllProducts(Model model) {
        model.addAttribute("products", productService.findAll());
        return "list";
    }


}
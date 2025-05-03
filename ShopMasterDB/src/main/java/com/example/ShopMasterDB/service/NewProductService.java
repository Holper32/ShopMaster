package com.example.ShopMasterDB.service;

import com.example.ShopMasterDB.model.NewProductDto;
import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.model.ProductDto;
import com.example.ShopMasterDB.model.ProductGuide;
import com.example.ShopMasterDB.repository.NewProductRepository;
import com.example.ShopMasterDB.repository.NewProductRepository;
import com.example.ShopMasterDB.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NewProductService {
    private final NewProductRepository newProductRepository;
    private final ProductRepository productRepository;
    public NewProductService(NewProductRepository newProductRepository, ProductRepository productRepository){
        this.newProductRepository=newProductRepository;
        this.productRepository=productRepository;
    }
    public void createProduct(NewProductDto newProductDto) {
        if (newProductRepository.existsById(newProductDto.getId())) {
            throw new IllegalArgumentException("Продукт с ID " + newProductDto.getId() + " уже существует");
        }
        ProductGuide productGuide = new ProductGuide();
        productGuide.setId(newProductDto.getId());
        productGuide.setName(newProductDto.getName());
        productGuide.setPrice(newProductDto.getPrice());
        newProductRepository.save(productGuide);
    }
    @Transactional
    public Optional<Product> addProductFromCatalogSafe(ProductDto productDto) {
        Optional<ProductGuide> catalogProductOpt = newProductRepository.findByName(productDto.getName());
        if (catalogProductOpt.isEmpty()) {
            return Optional.empty();
        }

        ProductGuide catalogProduct = catalogProductOpt.get();
        Optional<Product> existingProduct = productRepository.findByName(productDto.getName());

        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setCount(product.getCount() + productDto.getCount());
            return Optional.of(productRepository.save(product));
        } else {
            Product newProduct = new Product();
            newProduct.setId(catalogProduct.getId());
            newProduct.setName(catalogProduct.getName());
            newProduct.setCount(productDto.getCount());
            newProduct.setPrice(catalogProduct.getPrice());
            return Optional.of(productRepository.save(newProduct));
        }
    }
    public boolean exitsById(Long id){
        return newProductRepository.existsById(id);
    }
    public List<ProductGuide> getAllGuideProducts() {
        return newProductRepository.findAll();
    }
    public boolean existsByName(String name) {
        return newProductRepository.findByName(name).isPresent();
    }
}

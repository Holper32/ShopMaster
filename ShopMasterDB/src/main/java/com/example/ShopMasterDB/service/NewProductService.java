package com.example.ShopMasterDB.service;

import com.example.ShopMasterDB.model.NewProductDto;
import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.model.ProductDto;
import com.example.ShopMasterDB.model.ProductGuide;
import com.example.ShopMasterDB.repository.NewProductRepository;
import com.example.ShopMasterDB.repository.NewProductRepository;
import com.example.ShopMasterDB.repository.ProductRepository;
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
    public Product addProductFromCatalog(ProductDto productDto){
        ProductGuide catalogProduct = newProductRepository.findByName(productDto.getName())
                .orElseThrow(() -> new IllegalArgumentException("Товар с названием '" + productDto.getName() + "' не найден в справочнике"));
        Optional<Product> existingProduct = productRepository.findByName(productDto.getName());
        //если существует то обновляем данные
        if (existingProduct.isPresent()){
            Product product=existingProduct.get();
            product.setCount(product.getCount()+productDto.getCount());
            return productRepository.save(product);
        }
        else{
            Product newProduct=new Product();
            newProduct.setId(catalogProduct.getId());
            newProduct.setName(catalogProduct.getName());
            newProduct.setCount(productDto.getCount());
            newProduct.setPrice(catalogProduct.getPrice());
            return productRepository.save(newProduct);
        }
    }
    public boolean exitsById(Long id){
        return newProductRepository.existsById(id);
    }
    public List<ProductGuide> getAllGuideProducts() {
        return newProductRepository.findAll();
    }
}

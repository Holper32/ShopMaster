package com.example.ShopMasterDB.service;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.repository.ProductRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private static final int LOW_STOCK_THESHOLD = 5;
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }



    public List<Product> findAll(){
            return productRepository.findAll();
        }

        public  Product create(Product product){
            Optional <Product> optionalProduct = productRepository.findByProduct(product.getName());
            if(optionalProduct.isPresent()){
                throw new IllegalStateException("Товар с таким именем уже существует");
            }
            Product saveProduct = productRepository.save(product);
        checkStockLevel(saveProduct);
        return saveProduct;
        }

    public void delete(Long id) {
        Optional <Product> optionalProduct = productRepository.findById(id);
        if(optionalProduct.isEmpty()){
            throw new IllegalStateException("Товар с таким id:" + id + " не существует");
        }
        productRepository.deleteById(id);
    }
    @Transactional
    public void update(Long id, String name, String count, String price) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Товар с таким id:" + id + " не существует"));

        if (name != null && !name.equals(product.getName())) {
            if (productRepository.findByProduct(name).isPresent()) {
                throw new IllegalStateException("Товар с таким именем уже существует");
            }
            product.setName(name);
        }

        if (count != null) {
            product.setCount(Integer.parseInt(count));
        }

        if (price != null) {
            product.setPrice(Integer.parseInt(price));
        }
        checkStockLevel(product);
    }
    private void checkStockLevel(Product product) {
        if (product.getCount() <= LOW_STOCK_THESHOLD) {
            sendLowStockNotification(product);
        }
    }
    private void sendLowStockNotification(Product product) {
        System.out.println("Внимание! Товар '" + product.getName() +
                "' заканчивается. Остаток: " + product.getCount());
    }

    @Scheduled(fixedRate = 86400000) //Это проверка товара раз в день будет
    public void scheduledStockCheck(){
        productRepository.findAll()
                .stream()
                .filter(p -> p.getCount() <= LOW_STOCK_THESHOLD)
                .forEach(this::sendLowStockNotification);
    }
    // Добавьте эти методы в ProductService:

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public void update(Long id, Product product) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Product not found"));

        existingProduct.setName(product.getName());
        existingProduct.setCount(product.getCount());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setPopularity(product.getPopularity());

        productRepository.save(existingProduct);
    }

    public List<Product> findTopPopularProducts() {
        return productRepository.findTopPopularProducts();
    }
}


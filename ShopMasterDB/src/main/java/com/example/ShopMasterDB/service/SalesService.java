package com.example.ShopMasterDB.service;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.model.ProductGuide;
import com.example.ShopMasterDB.model.SaleDTO;
import com.example.ShopMasterDB.model.Sales;
import com.example.ShopMasterDB.repository.ProductGuideRepository;
import com.example.ShopMasterDB.repository.ProductRepository;
import com.example.ShopMasterDB.repository.SalesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SalesService {
    private final SalesRepository salesRepository;
    private final ProductGuideRepository productGuideRepository;
    private final ProductRepository productRepository;

    public SalesService(SalesRepository salesRepository,
                        ProductGuideRepository productGuideRepository, ProductRepository productRepository) {
        this.salesRepository = salesRepository;
        this.productGuideRepository = productGuideRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Optional<Sales> addSaleFromProductGuide(SaleDTO saleDTO) {
        Optional<ProductGuide> productGuideOpt = productGuideRepository.findByName(saleDTO.getProduct());
        if (!productGuideOpt.isPresent()) {
            throw new IllegalArgumentException("Товар '" + saleDTO.getProduct() + "' не найден в справочнике");
        }
        Optional<Product> productOpt = productRepository.findByName(saleDTO.getProduct());
        if (!productOpt.isPresent()) {
            throw new IllegalArgumentException("Товар '" + saleDTO.getProduct() + "' отсутствует на складе");
        }

        Product product = productOpt.get();
        if (product.getCount() < saleDTO.getCount()) {
            throw new IllegalArgumentException("Недостаточно товара '" + saleDTO.getProduct() +
                    "'. Доступно: " + product.getCount());
        }
        product.setCount(product.getCount() - saleDTO.getCount());
        productRepository.save(product);

        return Optional.of(createSale(saleDTO, productGuideOpt.get()));
    }
    private Sales createSale(SaleDTO saleDTO, ProductGuide productGuide) {
        Sales sale = new Sales();
        sale.setProductId(productGuide.getId());
        sale.setName(productGuide.getName());
        sale.setCount(saleDTO.getCount());
        sale.setPrice(productGuide.getPrice());
        sale.setDate(LocalDateTime.now());
        return salesRepository.save(sale);
    }


    public List<Sales> findByName(String name) {
        return salesRepository.findAllByName(name);
    }

    public List<Sales> findByNameContaining(String name) {
        return salesRepository.findByNameContainingIgnoreCase(name);
    }

    public Optional<Sales> findById(Long id) {
        return salesRepository.findById(id);
    }
    public boolean existByName (String product) {
        return salesRepository.findByName(product).isPresent();
    }
}
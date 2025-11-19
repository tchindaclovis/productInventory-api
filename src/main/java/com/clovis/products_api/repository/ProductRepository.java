package com.clovis.products_api.repository;

import com.clovis.products_api.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Product findByName(String name);
    Optional<Product> findByProductId(Long productId);
    List<Product> findByStockQuantityLessThan(int quantity);


}

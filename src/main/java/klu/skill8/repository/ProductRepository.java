package klu.skill8.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import klu.skill8.model.Product;

public interface ProductRepository extends JpaRepository<Product,Integer>{

    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min,double max);

    @Query("SELECT p FROM Product p ORDER BY p.price")
    List<Product> sortByPrice();

    @Query("SELECT p FROM Product p WHERE p.price > ?1")
    List<Product> expensiveProducts(double price);
}